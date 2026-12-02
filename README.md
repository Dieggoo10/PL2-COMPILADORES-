# Compilador de C− a RISC-V (PL2, Apartado 1, segunda parte)

Compilador en Java con ANTLR 4.13.2. Recibe un `.c` en C− y, si no hay errores, genera un `.s` para Ripes (RV32IM). Si hay errores los muestra todos con su línea y no genera código.

Cubre los niveles **básico**, **medio** y **avanzado**: `for`, `%`, menos unario, `char`, `bool`, y `&&`, `||` y `!` en cortocircuito, con reglas de mezcla de tipos, y tres optimizaciones del Tema 10 que se activan con opciones.

## Compilar y ejecutar en Windows

Hace falta un JDK (`java` y `javac` en el PATH). Desde esta carpeta:

```bat
compilar.bat                          :: genera el parser con ANTLR (carpeta generado\) y compila (carpeta clases\)
cminus.bat ..\pruebas_cminus\prueba02.c          :: deja prueba02.s al lado del .c
cminus.bat ..\pruebas_cminus\prueba02.c salida.s :: o con el nombre que se quiera
cminus.bat -tabla ..\pruebas_cminus\semantica01.c  :: además muestra la tabla de símbolos
cminus.bat -O ..\pruebas_cminus\prueba02.c       :: con todas las optimizaciones
probar.bat                            :: compila todas las baterías: salida\ sin optimizar, salida_O\ optimizado
```

`cminus.bat carpeta [carpeta_salida]` compila todos los `.c` de una carpeta. El `.s` se abre en Ripes tal cual (Editor → Open, o pegar el texto), con un procesador que tenga la extensión **M**. En Linux/macOS: `sh compilar.sh` y `sh cminus.sh ...`.

## Ficheros

| Fichero | Qué hace |
|---|---|
| `CMinus.g4` | La gramática de la PL1, sin cambios. |
| `Compilador.java` | `main`: análisis léxico y sintáctico, semántico y generación; recoge y muestra los errores. |
| `Tipo.java`, `Simbolo.java`, `TablaSimbolos.java` | Tabla de símbolos con ámbitos. |
| `AnalizadorSemantico.java` | Visitor que construye la tabla, hace las comprobaciones y calcula el registro de activación. |
| `GeneradorRiscV.java` | Visitor que genera el ensamblador directamente desde el árbol (con el plegado de constantes y la reducción de fuerza). |
| `Mirilla.java` | Optimización de mirilla sobre el ensamblador generado. |
| `Errores.java` | Lista de errores con el formato `Error semántico (línea N): ...`. |
| `pruebas_propias/` | Programas propios (válidos y erróneos). |

## Diseño (resumen para la memoria)

**Traducción directa desde el árbol con visitors**, sin código intermedio: C− es pequeño, cada construcción tiene un patrón fijo (los de `riscv/PATRONES.md`, iguales a los ejemplos hechos a mano) y así el código generado se parece al escrito a mano. El precio es que las optimizaciones (nivel avanzado) se harán sobre el árbol (plegado de constantes) o como mirilla sobre las instrucciones generadas, no sobre cuádruplas.

**Tabla de símbolos.** Pila de ámbitos; cada ámbito es una tabla hash `nombre → Simbolo`. Se abre el ámbito global (con `input` y `output` predefinidas), uno por función (parámetros y variables del principio del cuerpo juntos) y uno por cada bloque `{ }` anidado. La búsqueda va del ámbito interno al global (ocultación). Cada entrada guarda: nombre, categoría (variable, parámetro, función), tipo, si es array y su tamaño, línea de declaración, si es global o su desplazamiento respecto a `s0`, y en las funciones la lista de parámetros, las locales y el tamaño del marco. `-tabla` imprime cada ámbito al cerrarse.

**Comprobaciones semánticas** (todas las del enunciado): declarar antes de usar (por eso `semantica09` se rechaza: C− no tiene prototipos), sin repetir nombre en el mismo ámbito, `input`/`output` no redeclarables, nada de variables ni parámetros `void`, la última declaración es `void main(void)`, número de argumentos, parámetro array solo recibe un array, solo se llama a funciones y una función no se usa como variable, `void` no devuelve valor ni se usa como valor, `int` siempre devuelve valor, array solo indexado (salvo como argumento array) y variable simple no indexada. Si hay errores léxicos o sintácticos no se hace el análisis semántico (el árbol estaría incompleto). Las mezclas de tipos están en la sección siguiente.

**Registro de activación** (igual para todas las funciones; `s0` es el puntero de marco):

```
direcciones altas
        +------------------------+  <- s0 (= sp al entrar)
 s0-4   | ra                     |
 s0-8   | s0 del llamador        |
 s0-12  | parámetro 1 (de a0)    |   un parámetro array guarda la dirección
 s0-16  | parámetro 2 (de a1)    |
  ...   | locales escalares      |   también las de bloques anidados
        | arrays locales         |   al final, para que los escalares queden cerca de s0
        | relleno hasta 16       |
        +------------------------+  <- sp tras el prólogo
        | temporales guardados   |   solo durante una llamada
direcciones bajas
```

Tamaño = `8 + 4·(parámetros + escalares) + 4·(elementos de arrays locales)`, redondeado a 16. Cada función generada lleva en un comentario su marco y dónde está cada variable.

**Expresiones y llamadas.** Cada subexpresión deja su valor en el siguiente temporal libre (`t0`…`t6`). En una llamada: argumentos de izquierda a derecha en temporales, copia a `a0`–`a7`, se guardan en la pila los temporales vivos, `call`, `mv tK, a0`, y se recuperan. Si los argumentos no caben en los temporales libres, se apilan según se calculan y se cargan en `a0`–`a7` desde la pila. Los índices negativos saltan a `error_indice` (llamada 93, código 1).

## Nivel avanzado: `char`, `bool` y mezclas de tipos

**Representación.** Todos los valores ocupan una palabra de 4 bytes (`.word`, `lw`, `sw`), así que las variables, los parámetros y los arrays se tratan igual sea cual sea su tipo. Un `char` guarda su código ASCII (`'a'` → `li t0, 97`; `'\n'` → 10). Un `bool` vale siempre 0 o 1: `true` es 1 y `false` es 0, y las comparaciones, `&&`, `||` y `!` normalizan su resultado con `slt`, `seqz` o `snez`.

**Cómo se muestran.** `output` admite `int`, `char` y `bool` y siempre imprime el número seguido de un salto de línea (llamada 1): un `char` muestra su código y un `bool` muestra 0 o 1. Se ha elegido así porque el enunciado define `output(x)` como "muestra el entero x", y las ampliaciones solo muestran enteros.

**Mezclas que acepta el análisis semántico:**

| Construcción | int / char | bool |
|---|---|---|
| `+ - * / %` y menos unario | sí; el resultado es `int` | error |
| `< <= > >=` | sí; el resultado es `bool` | error |
| `== !=` | entre dos numéricos (`int` o `char`) | solo entre dos `bool` |
| `&&`, `||`, `!` | sí (distinto de 0 es cierto); el resultado es `bool` | sí |
| condición de `if`, `while`, `for` | sí, como en C (`while (1)` vale) | sí |
| asignación, argumento, `return` | `int` y `char` se mezclan libremente (no se trunca el valor) | solo se le puede asignar un `bool`, y un `bool` solo se puede asignar a un `bool` |
| índice de un array | sí | error |
| argumento de un parámetro array | el tipo de los elementos tiene que coincidir (`char[]` no vale para `int[]`) | ídem |

En resumen, `int` y `char` forman un único grupo de tipos numéricos, como en C, y `bool` es un tipo aparte con el que no se puede hacer aritmética. La única concesión es que cualquier valor sirve como condición. `pruebas_propias/propia05_tipos.c` tiene las mezclas que se aceptan y `error03_tipos.c` las que se rechazan (10 errores).

## Nivel avanzado: optimizaciones

Se activan por separado para poder medir cada una: `-Oplegado`, `-Ofuerza`, `-Omirilla`, o todas a la vez con `-O`. Sin opciones el código sigue exactamente los patrones de `riscv/PATRONES.md`.

**1. Plegado de constantes y eliminación de ramas muertas** (`-Oplegado`, en el árbol). Si una subexpresión no tiene variables ni llamadas, se calcula al compilar y se genera un solo `li`. La aritmética de `int` en Java da la vuelta igual que la de RV32. Hay dos casos que no se pliegan o se pliegan con cuidado:
- una división o un resto entre 0 no se pliegan, para que el programa se comporte igual que sin optimizar;
- `&&` y `||` se pliegan respetando el cortocircuito: `0 && f()` vale 0 sin llamar a `f`.

Si la condición de un `if` o de un bucle es constante, solo se genera la rama que se ejecuta. Un `while (0)` no genera nada y un `while (1)` no evalúa la condición.

```asm
# prueba02:  a = 2 + 3 * 4;                    # prueba03:  if (0 == 1) output(9);
# antes                 # después             # antes                    # después
li   t0, 2              li  t0, 14            li   t0, 0                 # (nada)
li   t1, 3              sw  t0, -12(s0)       li   t1, 1
li   t2, 4                                    sub  t0, t0, t1
mul  t1, t1, t2                               seqz t0, t0
add  t0, t0, t1                               beqz t0, si_fin3
sw   t0, -12(s0)                              li   t0, 9 ... (output)
                                              si_fin3:
```

**2. Reducción de fuerza e instrucciones con inmediato** (`-Ofuerza`, en el árbol). Cuando el operando derecho es una constante, se evita cargarla en un registro:

| Antes | Después |
|---|---|
| `x * 2^k`: `li t1, 8 ; mul t0, t0, t1` | `slli t0, t0, 3` |
| `x + c` / `x - c`: `li t1, 1 ; add t0, t0, t1` | `addi t0, t0, 1` / `addi t0, t0, -1` |
| `x < c`: `li t1, c ; slt t0, t0, t1` | `slti t0, t0, c` |
| `x <= c`: `li t1, c ; slt t0, t1, t0 ; xori t0, t0, 1` | `slti t0, t0, c+1` |
| `x == 0`: `li t1, 0 ; sub t0, t0, t1 ; seqz t0, t0` | `seqz t0, t0` |
| `x / 1`, `x * 1`, `x + 0` | nada |

Solo se usa el inmediato si cabe en 12 bits. Sin `-Oplegado` solo cuentan los literales escritos tal cual; con él, cualquier subexpresión constante.

**3. Mirilla** (`-Omirilla`, en `Mirilla.java`, sobre el ensamblador generado). Mira instrucciones consecutivas sin etiquetas en medio y aplica estas reglas hasta que ninguna cambia nada:
- **Cargas redundantes:** `sw tA, M ; lw tB, M` pasa a ser `sw tA, M ; mv tB, tA`, o desaparece la carga si A = B. Es muy frecuente: `x = ...;` seguido de una sentencia que lee `x`, o un parámetro que se guarda en el prólogo (`sw a0, -12(s0)`) y se lee justo después. Lo mismo con las globales (`la`/`sw` seguido de `la`/`lw` de la misma variable).
- **Código inalcanzable:** se quita lo que hay detrás de un `j` o un `ret` hasta la siguiente etiqueta (por ejemplo, el `j si_finK` que queda tras un `return`).
- **Saltos a la instrucción siguiente:** se quita `j L` cuando lo siguiente es `L:`.
- **Movimientos inútiles:** se quita `mv tX, tX`.

```asm
# prueba06, factorial: prólogo y return        # antes                  # después
sw   a0, -12(s0)                               lw  t0, -12(s0)          mv  t0, a0
...                                            ...
mv   a0, t0                                    j   factorial_fin        j   factorial_fin
                                               j   si_fin1              # (quitado)
```

**Efecto medido** (instrucciones ejecutadas). Las he contado con un simulador RV32IM que ensambla igual que Ripes, sin relajar `call` ni `la`. En la columna "estáticas" van las instrucciones del `.s`, sin optimizar → con `-O`. Todas las configuraciones dan exactamente la misma salida y el mismo código de salida en todos los programas.

| Programa | sin opt. | plegado | fuerza | mirilla | todas (-O) | ahorro | estáticas |
|---|---:|---:|---:|---:|---:|---:|---|
| prueba01 (con `a = 0`) | 262 | 262 | 241 | 262 | 241 | 8 % | 41 → 39 |
| prueba02 | 85 | 69 | 79 | 82 | 65 | 24 % | 84 → 64 |
| prueba03 | 107 | 102 | 101 | 107 | 97 | 9 % | 79 → 65 |
| prueba04 | 134 | 134 | 132 | 132 | 130 | 3 % | 97 → 94 |
| prueba05 | 465 | 465 | 439 | 463 | 437 | 6 % | 126 → 121 |
| prueba06 | 506 | 506 | 465 | 493 | 452 | 11 % | 112 → 104 |
| prueba07 | 2083 | 2083 | 1943 | 2083 | 1943 | 7 % | 208 → 200 |
| ampliacion01 | 320 | 318 | 260 | 320 | 258 | 19 % | 83 → 74 |
| ampliacion02 | 91 | 87 | 88 | 90 | 83 | 9 % | 74 → 66 |
| ampliacion03 | 173 | 173 | 163 | 167 | 157 | 9 % | 138 → 127 |
| ampliacion04 | 286 | 286 | 260 | 284 | 258 | 10 % | 157 → 148 |
| ampliacion05 | 92 | 92 | 86 | 90 | 84 | 9 % | 105 → 95 |
| propia06_constantes | 3441 | 3413 | 2632 | 3040 | 2205 | 36 % | 181 → 120 |

**Para la memoria hay que repetir alguna medida en Ripes.** Carga los dos `.s` (de `salida\` y de `salida_O\`), ejecuta y copia "Instructions retired" o "Cycles" del panel de estadísticas. Los ciclos dependen del procesador elegido (con el de un ciclo coinciden con las instrucciones). Es posible que los números de Ripes difieran en una o dos instrucciones de los míos si Ripes cuenta el `ecall` final de otra manera.

## Pruebas

Verificado ensamblando con `llvm-mc` (RV32IM) y ejecutando en un simulador RV32IM con las llamadas al sistema de Ripes y la misma `sp` inicial. Todos terminan con código 0 y la `sp` como al principio, salvo `propia01`, que debe terminar con código 1. **Falta probarlos en Ripes y sacar las capturas.**

| Programa | Resultado | Salida |
|---|---|---|
| prueba01 | **Rechazado** (léxico, línea 5: `'\q'` no es un carácter válido) | con `a = 0;` da `0 1 1 2 3 5 8 13 21 34` |
| prueba02 | Aceptado | `14 20 12 2 41 14` |
| prueba03 | Aceptado | `1 2 3 4` |
| prueba04 | Aceptado | `49 9 2` |
| prueba05 | Aceptado | `30 35 4` |
| prueba06 | Aceptado | `120 6 3` |
| prueba07 | Aceptado | `1 3 7 11 19 25 30 42` |
| prueba08 | Rechazado (sintáctico: `nota1` no es un identificador, solo letras) | |
| prueba09 | Rechazado (sintáctico: declaración después de una sentencia) | |
| prueba10 | Rechazado (sintáctico: comparación encadenada) | |
| semantica01 | Aceptado (ocultación de nombres) | `12 3 4` |
| semantica02 | Rechazado: `b` no está declarada (líneas 6 y 7) | |
| semantica03 | Rechazado: `n` declarada dos veces en el mismo ámbito | |
| semantica04 | Rechazado: `maximo` espera 2 argumentos y recibe 1 | |
| semantica05 | Rechazado: `anota()` es void y se usa como valor | |
| semantica06 | Rechazado: el array `v` se usa sin índice | |
| semantica07 | Rechazado: la función void `muestra` devuelve un valor | |
| semantica08 | Rechazado: la última declaración no es `void main(void)` | |
| semantica09 | Rechazado: `esImpar` se usa antes de declararse | |
| semantica10 | Rechazado: 3 errores (variable `void`, `k` pasado a un parámetro array, `cuenta` no declarada) | |
| ampliacion01 | Aceptado | `3 6 9 3 15 2` |
| ampliacion02 | Aceptado | `-8 8 5 12` |
| ampliacion03 | Aceptado | `2 1 0 3 4` |
| ampliacion04 | Aceptado | `0 1 0 1 3 7 8 9` |
| ampliacion05 | Aceptado | `2 99 3 1` |
| propia01_indice_negativo | Aceptado | `5` y termina con código 1 |
| propia02_llamadas_anidadas | Aceptado (nombres `ra`/`sp`/`add`, 8 parámetros, llamadas en argumentos) | `7 19 36 95` |
| propia03_arrays | Aceptado (array local de 1000, arrays como parámetro, `a = g[1] = b = 6`) | `1004 14 18 203` |
| propia04_bloques | Aceptado (bloques anidados, división negativa) | `3 2 1 8 10 -1 -1` |
| propia05_tipos | Aceptado (mezclas int/char, bool en condiciones, `while (1)` con `return`) | `67 68 1 0 1 0 7` |
| propia06_constantes | Aceptado (expresiones constantes, ramas muertas, `* 8`, `/ 1`, `% 1`, `-2147483647 - 1`) | `6 222 1 39600 39501 1 0 0 -2147483648 7` |
| error01_varios | Rechazado con 15 errores semánticos distintos | |
| error02_main | Rechazado: `main` con parámetros | |
| error03_tipos | Rechazado con 10 errores de mezcla de tipos | |

Las salidas son las mismas sin optimizar y con `-O`.

## Limitaciones conocidas

- Una expresión que necesite más de 7 temporales a la vez (anidamiento muy profundo por la derecha) se rechaza con un mensaje. No pasa en ninguna prueba.
- Como mucho 8 parámetros por función (los que caben en `a0`–`a7`).
- `input()` pasa el análisis semántico pero no se genera código (opcional del nivel avanzado).
- Nombres de variables o funciones que coinciden con un registro o una instrucción (`ra`, `sp`, `add`...) se emiten con `_` al final para no confundir al ensamblador.
