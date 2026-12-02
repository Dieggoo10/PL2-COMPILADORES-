# Compilador de C− a RISC-V (PL2, Apartado 1, segunda parte)

Compilador en Java con ANTLR 4.13.2 (carpeta `ejercicios/apartado_1_cminus/compilador/`). Recibe un `.c` en C− y, si no hay errores, genera un `.s` para Ripes (RV32IM). Si hay errores los muestra todos con su línea y no genera código.

Cubre los niveles **básico**, **medio** y **avanzado**: `for`, `%`, menos unario, `char`, `bool`, `&&`, `||` y `!` en cortocircuito con reglas de mezcla de tipos, expresiones sin límite de temporales, `input()` y dos optimizaciones (plegado de constantes y mirilla), activas por defecto y desactivables con `-O0`.

## Compilar y ejecutar

Hace falta un JDK (`java` y `javac` en el PATH).

**Windows**, desde la carpeta `compilador\`:

```bat
compilar.bat                                       :: genera el parser con ANTLR (generado\) y compila (clases\)
cminus.bat ..\pruebas_cminus\prueba02.c            :: deja prueba02.s al lado del .c
cminus.bat ..\pruebas_cminus\prueba02.c salida.s   :: o con el nombre que se quiera
cminus.bat -tabla ..\pruebas_semanticas\semantica01.c  :: además muestra la tabla de símbolos
cminus.bat -O0 ..\pruebas_cminus\prueba02.c        :: sin optimizaciones
probar.bat                                         :: compila pruebas_cminus y pruebas_propias en salida\
```

**macOS / Linux**, desde la carpeta `compilador/` (no hay scripts `.sh`, son los mismos comandos que hacen los `.bat`):

```sh
ANTLR=../../../bin/antlr-4.13.2-complete.jar
java -jar $ANTLR -visitor -no-listener -o generado CMinus.g4
mkdir -p clases && javac -encoding UTF-8 -cp $ANTLR -d clases generado/*.java *.java
java -cp "clases:$ANTLR" Compilador [-tabla] [-O0] ../pruebas_cminus/prueba02.c [salida.s]
```

Si en lugar de un fichero se pasa una carpeta (`cminus.bat carpeta [carpeta_salida]`), se compilan todos sus `.c`. El `.s` se abre en Ripes tal cual (Editor → Open, o pegar el texto), con un procesador que tenga la extensión **M**.

## Ficheros

| Fichero | Qué hace |
|---|---|
| `CMinus.g4` | La gramática de la PL1 (la misma que `gramaticas/CMinus.g4`, sin algunos comentarios). |
| `Compilador.java` | `main`: análisis léxico y sintáctico, semántico, generación y mirilla; recoge y muestra los errores; opciones `-tabla` y `-O0`. |
| `Tipo.java`, `Simbolo.java`, `TablaSimbolos.java` | Tabla de símbolos con ámbitos. |
| `AnalizadorSemantico.java` | Visitor que construye la tabla, hace las comprobaciones y calcula el registro de activación. |
| `GeneradorRiscV.java` | Visitor que genera el ensamblador directamente desde el árbol, con el plegado de constantes, el paso de temporales a la pila y la rutina de `input()`. |
| `Mirilla.java` | Optimización de mirilla sobre el ensamblador generado. |
| `Errores.java` | Lista de errores con el formato `Error semántico (línea N): ...`. |
| `compilar.bat`, `cminus.bat`, `probar.bat` | Scripts para Windows. |
| `pruebas_propias/` | Programas propios (válidos y erróneos). |

## Diseño (resumen para la memoria)

**Traducción directa desde el árbol con visitors**, sin código intermedio: C− es pequeño, cada construcción tiene un patrón fijo (los mismos que los ejemplos hechos a mano de `riscv/`) y así el código generado se parece al escrito a mano. El precio es que las optimizaciones se hacen sobre el árbol (plegado de constantes) o como mirilla sobre las instrucciones generadas, no sobre cuádruplas.

**Tabla de símbolos.** Pila de ámbitos; cada ámbito es una tabla hash `nombre → Simbolo`. Se abre el ámbito global (con `input` y `output` predefinidas), uno por función (parámetros y variables del principio del cuerpo juntos) y uno por cada bloque `{ }` anidado. La búsqueda va del ámbito interno al global (ocultación). Cada entrada guarda: nombre, categoría (variable, parámetro, función), tipo, si es array y su tamaño, línea de declaración, si es global o su desplazamiento respecto a `s0`, y en las funciones la lista de parámetros, las locales y el tamaño del marco. `-tabla` imprime cada ámbito al cerrarse.

**Comprobaciones semánticas** (todas las del enunciado): declarar antes de usar (por eso `semantica09` se rechaza: C− no tiene prototipos), sin repetir nombre en el mismo ámbito, `input`/`output` no redeclarables, nada de variables ni parámetros `void`, la última declaración es `void main(void)`, número de argumentos, parámetro array solo recibe un array, solo se llama a funciones y una función no se usa como variable, `void` no devuelve valor ni se usa como valor, `int` siempre devuelve valor, array solo indexado (salvo como argumento array) y variable simple no indexada. Si hay errores léxicos o sintácticos no se hace el análisis semántico (el árbol estaría incompleto). Las mezclas de tipos están en la sección del nivel avanzado.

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
        | temporales guardados   |   durante una llamada o al quedarse sin temporales
direcciones bajas
```

Tamaño = `8 + 4·(parámetros + escalares) + 4·(elementos de arrays locales)`, redondeado a 16. Cada función generada lleva en un comentario su marco y dónde está cada variable.

**Expresiones y llamadas.** Cada subexpresión deja su valor en el siguiente temporal libre de `t0`…`t5`; `t6` se reserva como registro auxiliar (dirección de globales y de elementos de array, y operando recuperado de la pila). En una llamada: argumentos de izquierda a derecha en temporales, copia a `a0`–`a7`, se guardan en la pila los temporales vivos, `call`, `mv tK, a0`, y se recuperan. Si los argumentos no caben en los temporales libres, se apilan según se calculan y se cargan en `a0`–`a7` desde la pila. Los índices negativos saltan a `error_indice` (llamada 93, código 1).

**Sin límite de temporales.** Antes de calcular el operando derecho de una operación binaria (o el valor de una asignación a un elemento de array), si ya no queda ningún temporal libre, el operando izquierdo se guarda en la pila (`addi sp, sp, -4 ; sw tK, 0(sp)`) y su temporal queda libre. Justo antes de operar se recupera en `t6` (`lw t6, 0(sp) ; addi sp, sp, 4`). Así cualquier expresión, por muy anidada que esté, se puede compilar con seis temporales.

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

En resumen, `int` y `char` forman un único grupo de tipos numéricos, como en C, y `bool` es un tipo aparte con el que no se puede hacer aritmética. La única concesión es que cualquier valor sirve como condición.

## Nivel avanzado: `input()`

`int input(void)` lee un entero de la consola de Ripes. Es una llamada normal a una rutina `input` que solo se añade al final del `.s` si el programa usa `input()`:

1. Lee una línea con la llamada 63 (`read`: `a0 = 0` entrada estándar, `a1` = buffer `_buffer_input`, `a2 = 16` bytes como máximo) y marca el final con un 0.
2. Salta los espacios del principio y admite un `-`.
3. Acumula dígitos (`valor = valor·10 + dígito`) hasta el primer carácter que no sea un dígito, y devuelve el valor en `a0`.

Si la línea no empieza por un número, devuelve 0. Es una función hoja que solo usa `a0`–`a2`, `a7` y `t0`–`t3`, y los temporales vivos ya los guarda el llamador como en cualquier llamada. Sus etiquetas internas y el buffer empiezan por `_`, que no puede aparecer en un identificador de C−, así que no chocan con las del programa.

## Nivel avanzado: optimizaciones

Las dos están **activas por defecto**; `-O0` las desactiva para comparar.

**1. Plegado de constantes** (en el árbol, `GeneradorRiscV.java`). Si una expresión no tiene variables ni llamadas, se calcula al compilar y se genera un solo `li`, con un comentario que indica la expresión original. Se aplica a todos los niveles de expresión (`||`, `&&`, comparaciones, `+ -`, `* / %`, unarios). La aritmética de `int` en Java da la vuelta igual que la de RV32. Una división o un resto entre 0 **no** se pliega, para que el programa se comporte igual que sin optimizar. Si el índice de un array es constante, no se genera la comprobación de índice negativo (y si es negativo, se salta directamente a `error_indice`).

```asm
# prueba02: a = 2 + 3 * 4;
# -O0                    # optimizado
li   t0, 2               li  t0, 14     # plegado: 2 + 3 * 4
li   t1, 3
li   t2, 4
mul  t1, t1, t2
add  t0, t0, t1
```

**2. Mirilla** (`Mirilla.java`, sobre el ensamblador generado). Mira cada instrucción junto con la siguiente (sin etiquetas en medio, porque a una etiqueta se puede llegar desde otro sitio) y aplica estas reglas hasta que ninguna cambia nada:

| Regla | Antes | Después |
|---|---|---|
| 1. Carga de lo que se acaba de guardar | `sw rA, X ; lw rB, X` | `sw rA, X ; mv rB, rA` (o nada si A = B) |
| 2. Dos cargas seguidas de lo mismo | `lw rA, X ; lw rB, X` | `lw rA, X ; mv rB, rA` (si `rA` no es la base de `X`) |
| 3. Guardar lo que se acaba de cargar | `lw rA, X ; sw rA, X` | `lw rA, X` |
| 4. Movimiento inútil | `mv rA, rA` | (nada) |
| 5. Salto a la instrucción siguiente | `j L` justo antes de `L:` | (nada) |

```asm
# prueba06, factorial
# -O0                                  # optimizado
sw   a0, -12(s0)                       sw  a0, -12(s0)
lw   t0, -12(s0)                       mv  t0, a0      # mirilla: el valor ya está en a0
...
j    factorial_fin                     # (quitado: factorial_fin: va justo después)
factorial_fin:                         factorial_fin:
```

**Efecto medido.** Instrucciones ejecutadas, contadas con un simulador RV32IM propio que imita las llamadas al sistema de Ripes; "estáticas" son las instrucciones del `.s`. En todos los programas la salida y el código de salida son exactamente los mismos con y sin `-O0`.

| Programa | ejecutadas `-O0` | ejecutadas optimizado | ahorro | estáticas |
|---|---:|---:|---:|---|
| prueba01 (con `a = 0`) | 261 | 261 | 0 % | 41 → 41 |
| prueba02 | 84 | 65 | 23 % | 84 → 65 |
| prueba03 | 103 | 100 | 3 % | 79 → 76 |
| prueba04 | 122 | 120 | 2 % | 97 → 95 |
| prueba05 | 450 | 447 | 1 % | 126 → 124 |
| prueba06 | 488 | 475 | 3 % | 112 → 110 |
| prueba07 | 2047 | 2039 | 0,4 % | 208 → 200 |
| semantica01 | 61 | 59 | 3 % | 61 → 59 |
| ampliacion01 | 319 | 317 | 1 % | 83 → 81 |
| ampliacion02 | 88 | 83 | 6 % | 74 → 68 |
| ampliacion03 | 164 | 161 | 2 % | 138 → 135 |
| ampliacion04 | 281 | 279 | 1 % | 157 → 156 |
| ampliacion05 | 86 | 84 | 2 % | 105 → 103 |
| propia01_indice_negativo | 34 | 29 | 15 % | 53 → 48 |
| propia02_llamadas_anidadas | 336 | 328 | 2 % | 228 → 226 |
| propia03_arrays | 19248 | 19240 | 0,04 % | 173 → 165 |
| propia04_bloques | 228 | 213 | 7 % | 133 → 115 |

**Para la memoria hay que repetir alguna medida en Ripes.** Compila el mismo programa con y sin `-O0`, carga los dos `.s`, ejecuta y copia "Instructions retired" o "Cycles" del panel de estadísticas. Los ciclos dependen del procesador elegido (con el de un ciclo coinciden con las instrucciones). Es posible que Ripes difiera en una o dos instrucciones si cuenta el `ecall` final de otra manera.

## Pruebas

Verificado ejecutando el código generado en un simulador RV32IM con las llamadas al sistema de Ripes. Todos terminan con código 0, salvo `propia01`, que debe terminar con código 1. Las salidas son las mismas con y sin `-O0`. **Falta probarlos en Ripes y sacar las capturas.**

| Programa | Resultado | Salida |
|---|---|---|
| prueba01 | **Rechazado** (léxico, línea 5: `'\q'` no es un carácter válido) | con `a = 0;` (versión del material) da `0 1 1 2 3 5 8 13 21 34` |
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
| error01_varios | Rechazado con 15 errores semánticos distintos | |
| error02_main | Rechazado: `main` con parámetros | |

Además se ha probado (sin dejarlo en `pruebas_propias/`):
- expresiones muy anidadas con arrays y llamadas, que obligan a pasar temporales a la pila;
- `input()` con entradas `3`, `  -4` y `10`;
- casos límite del plegado (división entre 0, índice constante negativo).

## Limitaciones conocidas

- Como mucho 8 parámetros por función (los que caben en `a0`–`a7`); con más se da un error semántico.
- `input()` lee como mucho 16 caracteres por línea y no avisa si lo escrito no es un número (devuelve lo que haya podido leer, o 0).
- Nombres de variables o funciones que coinciden con un registro o una instrucción (`ra`, `sp`, `add`...) se emiten con `_` al final para no confundir al ensamblador.
