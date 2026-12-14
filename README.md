# Cómo ejecutar cada parte (Windows y macOS)

**Requisitos:** un JDK instalado (`java -version` y `javac -version` tienen que funcionar en la terminal) y un navegador para Ripes. ANTLR no hay que instalarlo: está en `bin/antlr-4.13.2-complete.jar` y lo usan los scripts.

**Terminal:** en VS Code, *Terminal → New Terminal*. En Windows suele abrirse PowerShell: los scripts se llaman con `.\` delante (`.\cminus.bat`), lo que también funciona en `cmd`. En macOS se llaman con `sh` delante (`sh cminus.sh`). Todos los comandos de esta guía se escriben desde la carpeta indicada; las rutas son relativas a ella.

Cada carpeta tiene los mismos scripts en las dos versiones:

| Carpeta | Windows | macOS / Linux | Para qué |
|---|---|---|---|
| `ejercicios/apartado_1_cminus/compilador/` | `compilar.bat` | `compilar.sh` | Compilar el compilador (una vez, y cada vez que cambie su código) |
| | `cminus.bat` | `cminus.sh` | Compilar un programa C− a `.s` |
| | `probar.bat` | `probar.sh` | Compilar las cuatro baterías de prueba en `salida/` |
| `ejercicios/apartado_2_pokemontcg/traductor/` | `compilar.bat` | `compilar.sh` | Compilar el traductor (una vez, y cada vez que cambie su código) |
| | `traducir.bat` | `traducir.sh` | Traducir un log a retransmisión |

## Cómo ejecutar un `.s` en Ripes

La salida de los programas RISC-V (apartado 1) **no sale en la terminal de VS Code**, sino en la consola de Ripes:

1. Abrir https://ripes.me.
2. Pulsar el icono del procesador (chip, arriba a la izquierda) y elegir uno de 32 bits **con la extensión M** (RV32IM), por ejemplo *Single-cycle processor*. Sin la M, `mul`, `div` y `rem` dan error.
3. Pestaña **Editor**, *Input type: Assembly*. Pegar el contenido del `.s` en el panel izquierdo (en VS Code: abrir el `.s`, `Ctrl+A` / `Cmd+A` y copiar), o abrirlo con *File → Load Program*. Si no sale nada en rojo, se ha ensamblado bien.
4. Pulsar **Run** (⏩). La salida aparece en la **consola** de abajo. `Program exited with code: 0` lo escribe Ripes y no forma parte de la salida.
5. Para medir: pestaña **Processor**, cuadro de estadísticas, **Instructions retired** (o *Cycles*).

## Apartado 1, primera parte: ejemplos RISC-V a mano

Carpeta `ejercicios/apartado_1_cminus/riscv/`. Son ensamblador escrito a mano: **no se compilan ni se ejecutan desde VS Code**, se cargan directamente en Ripes como se explica arriba. Cada fichero lleva en sus comentarios el programa C− que traduce y su salida esperada:

| Fichero | Salida en la consola de Ripes |
|---|---|
| `ejemplo01_vacio.s` | nada (solo termina con código 0) |
| `ejemplo02_entero.s` | `42` |
| `ejemplo03_multiplicacion.s` | `42` |
| `ejemplo04_expresion.s` | `90`, `-3` |
| `ejemplo05_comparaciones.s` | `1`, `0`, `0`, `0`, `1` |
| `ejemplo06_cadena.s` | `Practica de compiladores, curso 2026`, `Siguiente: 2027` |
| `ejemplo07_if_anidado.s` | `1`, `2`, `3`, `4` |
| `ejemplo08_while.s` | `5`, `4`, `3`, `2`, `1`, `0` |
| `ejemplo09_array_global.s` | `61` |
| `ejemplo10_funcion_void.s` | `1`, `2`, `3` |
| `ejemplo11_funcion_parametros.s` | `123`, `12344` |
| `ejemplo12_recursiva.s` | `120`, `3628800`, `30` |

(cada valor en una línea)

## Apartado 1, segunda parte: compilador de C−

Se trabaja en dos pasos: en la terminal el compilador convierte un `.c` en un `.s` (o muestra los errores), y después ese `.s` se ejecuta en Ripes.

**1. Compilar el compilador** (la primera vez, y después de cada `git pull` que lo cambie), desde `ejercicios/apartado_1_cminus/compilador/`:

| Windows | macOS |
|---|---|
| `.\compilar.bat` | `sh compilar.sh` |

Debe terminar con `Compilador listo.` Crea las carpetas `generado/` y `clases/` (no se suben al repositorio).

**2. Compilar un programa C−**, desde la misma carpeta:

| Qué | Windows | macOS |
|---|---|---|
| Un programa (deja `prueba02.s` al lado del `.c`) | `.\cminus.bat ..\pruebas_cminus\prueba02.c` | `sh cminus.sh ../pruebas_cminus/prueba02.c` |
| Con otro nombre de salida | `.\cminus.bat ..\pruebas_cminus\prueba02.c salida.s` | `sh cminus.sh ../pruebas_cminus/prueba02.c salida.s` |
| Sin optimizaciones | `.\cminus.bat -O0 ..\pruebas_cminus\prueba02.c sinopt.s` | `sh cminus.sh -O0 ../pruebas_cminus/prueba02.c sinopt.s` |
| Mostrando la tabla de símbolos | `.\cminus.bat -tabla ..\pruebas_semanticas\semantica01.c` | `sh cminus.sh -tabla ../pruebas_semanticas/semantica01.c` |
| Todos los `.c` de una carpeta | `.\cminus.bat ..\pruebas_cminus salida` | `sh cminus.sh ../pruebas_cminus salida` |
| Las cuatro baterías (`pruebas_cminus`, `pruebas_semanticas`, `pruebas_ampliaciones` y `pruebas_propias`) en `salida/` | `.\probar.bat` | `sh probar.sh` |

En la terminal sale `Programa ACEPTADO. Código generado en …` o, si hay errores, cada uno con su línea (`Error semántico (línea 6): la variable b no está declarada`) y `Programa RECHAZADO`, sin generar `.s`.

**3. Ejecutar el `.s` en Ripes** y comparar con la salida esperada (las de `prueba01`–`07` están en la tabla de [Pruebas](#pruebas); las de las ampliaciones, en `pruebas_ampliaciones/salidas/`).

Comprobaciones recomendadas:

| Programa | Qué debe pasar |
|---|---|
| `../pruebas_cminus/prueba01.c` a `prueba07.c` | Aceptados; en Ripes dan la salida esperada |
| `../pruebas_cminus/prueba08.c` a `prueba10.c` | Rechazados (errores sintácticos) |
| `../pruebas_semanticas/semantica01.c` | Aceptado; en Ripes da `12`, `3`, `4` |
| `../pruebas_semanticas/semantica02.c` a `semantica10.c` | Rechazados (ver la tabla de [Pruebas](#pruebas)) |
| `../pruebas_ampliaciones/ampliacion01.c` a `05.c` | Aceptados; en Ripes dan lo que pone en `salidas/` |
| `pruebas_propias/propia01_indice_negativo.c` | En Ripes muestra `5` y termina con `Program exited with code: 1` |
| `pruebas_propias/error03_tipos.c` | Rechazado con 13 errores de tipos |
| `pruebas_propias/aviso01_sin_return.c` | Aceptado con 4 avisos (`Aviso (línea N): …`); en Ripes da `27` |

**Medir las optimizaciones:** compilar el mismo programa con y sin `-O0` (por ejemplo `prueba02.c` → `opt.s` y `sinopt.s`), ejecutar los dos en Ripes y comparar *Instructions retired*.

**Probar `input()`:** crear un `.c` con

```c
void main(void)
{
    int a;
    int b;
    a = input();
    b = input();
    output(a + b);
}
```

compilarlo y ejecutarlo en Ripes. La consola de Ripes espera a que se escriba un número y se pulse Enter.

## Apartado 2: traductor de logs a retransmisión

Aquí todo se ejecuta en la terminal: la retransmisión sale por pantalla.

**1. Compilar el traductor** (la primera vez, y después de cada `git pull` que lo cambie), desde `ejercicios/apartado_2_pokemontcg/traductor/`:

| Windows | macOS |
|---|---|
| `.\compilar.bat` | `sh compilar.sh` |

Debe terminar con `Traductor listo.`

**2. Traducir un log**, desde la misma carpeta:

| Qué | Windows | macOS |
|---|---|---|
| Retransmisión por pantalla (semilla 1) | `.\traducir.bat ..\logs_tcg_live\prueba_profe_1.txt` | `sh traducir.sh ../logs_tcg_live/prueba_profe_1.txt` |
| Con otra semilla (otras frases, mismos hechos) | `.\traducir.bat ..\logs_tcg_live\prueba_profe_1.txt -semilla 2` | `sh traducir.sh ../logs_tcg_live/prueba_profe_1.txt -semilla 2` |
| Guardarla en un fichero | `.\traducir.bat ..\logs_tcg_live\prueba_profe_1.txt -semilla 2 -o retransmision.txt` | `sh traducir.sh ../logs_tcg_live/prueba_profe_1.txt -semilla 2 -o retransmision.txt` |
| Un log con errores (no se traduce) | `.\traducir.bat ..\logs_de_error\log_e_6_ee.txt` | `sh traducir.sh ../logs_de_error/log_e_6_ee.txt` |

Los logs están en `../logs_tcg_live/` (`prueba_profe_1.txt`, `prueba_profe_2.txt`, `prueba_z.txt`, `partida_1.txt` … `partida_16.txt`) y en `../logs_de_error/`. La misma semilla da siempre el mismo texto. Con un log erróneo se muestran los errores con su línea y `LOG RECHAZADO: no se traduce.`

Para ver los distintos finales: `partida_14` (rendición), `partida_16` (mazo agotado), `partida_8` y `partida_9` (sin Pokémon en la banca), `partida_5` (todos los Pokémon del rival K.O.), `partida_6` (premios).

---

# Compilador de C− a RISC-V (PL2, Apartado 1, segunda parte)

Compilador en Java con ANTLR 4.13.2 (carpeta `ejercicios/apartado_1_cminus/compilador/`). Recibe un `.c` en C− y, si no hay errores, genera un `.s` para Ripes (RV32IM). Si hay errores los muestra todos con su línea y no genera código.

Cubre los niveles **básico**, **medio** y **avanzado**: `for`, `%`, menos unario, `char`, `bool`, `&&`, `||` y `!` en cortocircuito con reglas de mezcla de tipos, expresiones sin límite de temporales, `input()` y dos optimizaciones (plegado de constantes y mirilla), activas por defecto y desactivables con `-O0`.

## Compilar y ejecutar

Ver [Cómo ejecutar cada parte](#cómo-ejecutar-cada-parte-windows-y-macos) al principio de este README. Resumen: `compilar.bat` / `sh compilar.sh` una vez, y después `cminus.bat [-tabla] [-O0] fichero.c [salida.s]` / `sh cminus.sh …`. Si en lugar de un fichero se pasa una carpeta, se compilan todos sus `.c`. Si la entrada no acaba en `.c`, la salida por defecto es el mismo nombre con `.s` añadido, y nunca se escribe ni se borra el propio fichero de entrada.

## Ficheros

| Fichero | Qué hace |
|---|---|
| `CMinus.g4` | La gramática de la PL1 (la misma que `gramaticas/CMinus.g4`, sin algunos comentarios). |
| `Compilador.java` | `main`: análisis léxico y sintáctico, semántico, generación y mirilla; recoge y muestra los errores; opciones `-tabla` y `-O0`. |
| `Tipo.java`, `Simbolo.java`, `TablaSimbolos.java` | Tabla de símbolos con ámbitos. |
| `AnalizadorSemantico.java` | Visitor que construye la tabla, hace las comprobaciones y calcula el registro de activación. |
| `GeneradorRiscV.java` | Visitor que genera el ensamblador directamente desde el árbol, con el plegado de constantes, el paso de temporales a la pila y la rutina de `input()`. |
| `Mirilla.java` | Optimización de mirilla sobre el ensamblador generado. |
| `Errores.java` | Lista de errores con el formato `Error semántico (línea N): ...` y de avisos (`Aviso (línea N): ...`), que no impiden generar código. |
| `compilar.bat`, `cminus.bat`, `probar.bat` | Scripts para Windows. |
| `compilar.sh`, `cminus.sh`, `probar.sh` | Los mismos scripts para macOS / Linux. |
| `pruebas_propias/` | Programas propios (válidos y erróneos). |

## Diseño (resumen para la memoria)

**Traducción directa desde el árbol con visitors**, sin código intermedio: C− es pequeño, cada construcción tiene un patrón fijo (los mismos que los ejemplos hechos a mano de `riscv/`) y así el código generado se parece al escrito a mano. El precio es que las optimizaciones se hacen sobre el árbol (plegado de constantes) o como mirilla sobre las instrucciones generadas, no sobre cuádruplas.

**Tabla de símbolos.** Pila de ámbitos; cada ámbito es una tabla hash `nombre → Simbolo`. Se abre el ámbito global (con `input` y `output` predefinidas), uno por función (parámetros y variables del principio del cuerpo juntos) y uno por cada bloque `{ }` anidado. La búsqueda va del ámbito interno al global (ocultación). Cada entrada guarda: nombre, categoría (variable, parámetro, función), tipo, si es array y su tamaño, línea de declaración, si es global o su desplazamiento respecto a `s0`, y en las funciones la lista de parámetros, las locales y el tamaño del marco. `-tabla` imprime cada ámbito al cerrarse.

**Comprobaciones semánticas** (todas las del enunciado): declarar antes de usar (por eso `semantica09` se rechaza: C− no tiene prototipos), sin repetir nombre en el mismo ámbito, `input`/`output` no redeclarables, nada de variables ni parámetros `void`, la última declaración es `void main(void)`, número de argumentos, parámetro array solo recibe un array, solo se llama a funciones y una función no se usa como variable, `void` no devuelve valor ni se usa como valor, en una función `int` cada `return` lleva valor, array solo indexado (salvo como argumento array) y variable simple no indexada. Si hay errores léxicos o sintácticos no se hace el análisis semántico (el árbol estaría incompleto). Las mezclas de tipos están en la sección del nivel avanzado.

**Aviso (comprobación extra): función no `void` que puede terminar sin `return`.** El enunciado no pide comprobar que todos los caminos acaben en un `return`, así que no es un error: se muestra `Aviso (línea N): ...` y el programa se compila igual, como un *warning* de GCC. Se considera que una sentencia no deja seguir al final de la función si es un `return`, un bloque que contiene uno, un `if`/`else` con `return` en las dos ramas, o un bucle con condición constante cierta o un `for` sin condición (C− no tiene `break`, así que de ellos solo se sale con `return`). Es un análisis conservador: en `if (x < 0) return -1; if (x == 0) return 0; if (x > 0) return 1;` avisa aunque siempre se devuelve algo, y por eso no puede ser un error.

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

**Expresiones y llamadas.** Cada subexpresión deja su valor en el siguiente temporal libre de `t0`…`t5`; `t6` se reserva como registro auxiliar (dirección de globales y de elementos de array, y operando recuperado de la pila). En una llamada: argumentos de izquierda a derecha en temporales, copia a `a0`–`a7`, se guardan los temporales vivos en un bloque de la pila, `call`, `mv tK, a0`, y se recuperan. El bloque se redondea para que `sp` esté alineado a 16 bytes en cada `call`, como exige el convenio de llamada de RISC-V, aunque en ese momento haya operandos pasados a la pila (el generador lleva la cuenta de lo apilado; si no hay temporales vivos y la pila no está alineada, solo se reserva el relleno). Si los argumentos no caben en los temporales libres, se apilan según se calculan y se cargan en `a0`–`a7` desde la pila. Los índices negativos saltan a `error_indice` (llamada 93, código 1).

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
| asignación, argumento, `return` | `int` y `char` se mezclan libremente (no se trunca el valor) | solo se le puede asignar un `bool`, y un `bool` solo se puede asignar a un `bool` (`output` admite los tres) |
| índice de un array | sí | error |
| argumento de un parámetro array | el tipo de los elementos tiene que coincidir (`char[]` no vale para `int[]`) | ídem |

En resumen, `int` y `char` forman un único grupo de tipos numéricos, como en C, y `bool` es un tipo aparte con el que no se puede hacer aritmética. La única concesión es que cualquier valor sirve como condición. La prueba `pruebas_propias/error03_tipos.c` comprueba cada fila de la tabla.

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
| prueba01 | 261 | 261 | 0 % | 41 → 41 |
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
| propia02_llamadas_anidadas | 334 | 326 | 2 % | 226 → 224 |
| propia03_arrays | 19248 | 19240 | 0,04 % | 173 → 165 |
| propia04_bloques | 228 | 213 | 7 % | 133 → 115 |

**Para la memoria hay que repetir alguna medida en Ripes.** Compila el mismo programa con y sin `-O0`, carga los dos `.s`, ejecuta y copia "Instructions retired" o "Cycles" del panel de estadísticas. Los ciclos dependen del procesador elegido (con el de un ciclo coinciden con las instrucciones). Es posible que Ripes difiera en una o dos instrucciones si cuenta el `ecall` final de otra manera.

## Pruebas

Verificado ejecutando el código generado en un simulador RV32IM con las llamadas al sistema de Ripes. Todos terminan con código 0, salvo `propia01`, que debe terminar con código 1. Las salidas son las mismas con y sin `-O0`. El simulador comprueba también que `sp` es múltiplo de 16 en cada `call`. **Falta probarlos en Ripes y sacar las capturas.**

| Programa | Resultado | Salida |
|---|---|---|
| prueba01 | Aceptado | `0 1 1 2 3 5 8 13 21 34` |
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
| error03_tipos | Rechazado con 13 errores: mezclas de tipos con `bool` y array demasiado grande | |
| aviso01_sin_return | Aceptado con 4 avisos: funciones no `void` que pueden terminar sin `return` (las otras 4 del fichero, que devuelven por todos los caminos, no dan aviso) | `27` |

Además se ha probado (sin dejarlo en `pruebas_propias/`):
- expresiones muy anidadas con arrays y llamadas, que obligan a pasar temporales a la pila;
- `input()` con entradas `3`, `  -4` y `10`;
- casos límite del plegado (división entre 0, índice constante negativo).

## Limitaciones conocidas

- Un array tiene como mucho 1 048 576 elementos (4 MiB); si se declara uno más grande se da un error semántico.
- Como mucho 8 parámetros por función (los que caben en `a0`–`a7`); con más se da un error semántico.
- `input()` lee como mucho 16 caracteres por línea y no avisa si lo escrito no es un número (devuelve lo que haya podido leer, o 0).
- Nombres de variables o funciones que coinciden con un registro o una instrucción (`ra`, `sp`, `add`...) se emiten con `_` al final para no confundir al ensamblador.

---

# Traductor de logs de Pokémon TCG Live a retransmisión (PL2, Apartado 2)

Carpeta `ejercicios/apartado_2_pokemontcg/traductor/`. Recibe un log de partida, lo analiza con la gramática de la PL1 (`gramaticas/PokemonTCG.g4`, con las correcciones descritas en [Correcciones de la PL1](#correcciones-de-la-gramática-de-la-pl1)) y, si es correcto, escribe la partida en prosa. Si el log tiene errores léxicos o sintácticos, los muestra con su línea y no traduce.

**Estilo elegido: retransmisión**, en **castellano**: la partida narrada en directo, en presente, con el ritmo y las exclamaciones de un comentarista deportivo. Las exclamaciones se reservan para lo importante (golpes fuertes, K.O., premios, evoluciones a Mega o ex, inicio de algunos turnos y el final), para que no pierdan fuerza. Los nombres de cartas, ataques y jugadores se mantienen como en el log; los tipos de energía (Grass, Fire...) se traducen porque no son nombres de cartas.

## Compilar y ejecutar

Ver [Cómo ejecutar cada parte](#cómo-ejecutar-cada-parte-windows-y-macos) al principio de este README. Resumen: `compilar.bat` / `sh compilar.sh` una vez, y después `traducir.bat log.txt [-semilla N] [-o salida.txt]` / `sh traducir.sh …`. La misma semilla da siempre el mismo texto; semillas distintas dan textos distintos (en las partidas de prueba, entre la semilla 1 y la 2 coinciden alrededor del 6–11 % de las frases).

## Ficheros

| Fichero | Qué hace |
|---|---|
| `Traductor.java` | `main`: análisis léxico y sintáctico (con `erroresPokemon` de la PL1), construcción de la partida y narración. Opciones `-semilla` y `-o`. |
| `Partida.java` | Recorre el árbol de ANTLR y construye la partida: preparación, lista de turnos con sus eventos y final. Los datos de cada línea los extrae `constructorAst.extraer` de la PL1. |
| `Narrador.java` | Pasa de los eventos al texto: plantillas, agrupación de acciones, referencias y estado de la partida. |
| `Variador.java` | Elección de plantillas con semilla y sin repeticiones cercanas. |
| `Texto.java` | Castellano: números en letra, concordancia, enumeraciones ("A, B y C", "y" → "e"), ordinales, mayúsculas. |
| `ejemplos/` | Retransmisiones generadas: `prueba_profe_1` (el `DrCompiler_Log_1` del material) con las semillas 1 y 2, `prueba_profe_2` y `partida_6`. |

Se reutilizan de la PL1, sin modificarlos, `astPokemon.java`, `constructorAst.java` y `erroresPokemon.java` (los scripts los compilan desde `../gramaticas/`).

## Diseño

**1. Del árbol a la partida** (`Partida.desdeArbol`). Se recorre el árbol sintáctico: `setupSection` da la preparación, cada `turnSection` un turno y `endSection` el final (el motivo sale del primer token: `OPPONENT_CONCEDED`, `DECK_OUT`...). Las reglas envoltorio (`turnAction`, `subLine`, `setupLine`) se atraviesan hasta llegar a la línea concreta, y cada línea se convierte en un **evento** con el nombre de su regla y sus datos (jugadores, cartas, Pokémon con su dueño, números, nombre del ataque). Además:
- Las sub-líneas (las que empiezan por `-`) son efectos de la línea anterior y se cuelgan de ella como *detalles*: el `- DudeJaden drew 8 cards.` pertenece al `played Lillie's Determination.`.
- Las listas `• A, B, C` se cuelgan del evento al que detallan, y el desglose del daño del ataque al que pertenece.
- La revisión entre turnos (`Pokémon Checkup`) es un evento con sus líneas dentro.
- Se anota la clase de cada carta (Pokémon, partidario, objeto, herramienta, estadio, energía) mirando la regla de `cardName`, para escribir "baja **a** Riolu" pero "usa Ultra Ball" o "despliega el estadio Full Metal Lab".
- Los nombres de jugador con basura de codificación (`áZeredev`) se unifican con el jugador conocido.

**2. De la partida al texto** (`Narrador`). Un párrafo de introducción (sorteo, mulligans, manos iniciales y Pokémon colocados), un párrafo por turno y un cierre con el ganador, cómo ganó (premios, rendición, sin banca, mazo agotado, sin Pokémon en juego), el número de turnos, el marcador de premios y el golpe más fuerte. Dentro de un turno, cada evento se convierte en:
- una **acción**: una cláusula que empieza por el verbo y tiene un jugador como sujeto ("baja a Riolu a la banca");
- o una **frase completa** (ataques, K.O., premios, cambios forzados del activo).

Las acciones seguidas del mismo jugador se juntan en una frase de hasta tres ("roba Night Stretcher, le da una Basic Fighting Energy a su Riolu y equipa la herramienta Premium Power Pro"). Si el sujeto es el mismo que el de la frase anterior, no se repite y se pone un conector ("Ahora,", "A continuación,", "Sin perder tiempo,", "Y ojo, que"...).

**Estado de la partida.** El narrador lleva la cuenta de los premios de cada jugador, los Pokémon derribados, el Pokémon activo de cada uno, el mayor daño visto y quién perdió un Pokémon en el turno anterior. Con eso elige la expresión según el contexto:

| Situación | Ejemplo |
|---|---|
| Daño bajo (≤ 50), medio o alto (≥ 200) | "apenas 20 puntos de daño" / "130 de daño" / "¡nada menos que 270 puntos de daño!" |
| Nuevo récord de daño | "¡El mayor daño que hemos visto hoy!" |
| K.O. normal, del Pokémon atacado o decisivo | "¡cae fuera de combate!" / "¡el golpe lo deja fuera de combate!" / "¡Es el golpe definitivo!" |
| Premio: el n-ésimo, varios a la vez o el último | "¡Segundo premio para DudeJaden!" / "¡eso vale tres premios!" / "¡se lleva su último premio y cierra la partida!" |
| Marcador al empezar el turno | "¡DrCompiler necesita remontar un 2 a 0! De momento, ..." / "Dominando por 4 premios a 0, ..." |
| Pokémon perdido en el turno anterior | "Tras perder a Mega Lucario ex, DudeJaden..." |
| Evolución a Mega o ex | "¡Atención, que DudeJaden evoluciona a su Riolu! ¡Mega Lucario ex entra en escena!" |
| Pase de turno sin ataque | "y pasa turno sin atacar" (solo si en el turno no hubo ataque) |

## Variación y naturalidad

- **Plantillas.** Cada tipo de acción, incluidos los efectos secundarios (barajar, descartar, recuperar cartas, estados, contadores, curaciones...), tiene varias formas de decirse (de 2 a 7) que significan lo mismo con otras palabras. `Variador.elige(clave, opciones...)` elige una al azar con un `Random` inicializado con la semilla. Para no repetirse:
  - recuerda las últimas usadas de cada clave y no las repite mientras queden otras;
  - evita que las últimas elecciones de cualquier tipo empiecen por el mismo verbo ("recurre a X... recurre a Y").
- **Agrupar y omitir.**
  - Las energías unidas seguidas se juntan por Pokémon ("le da dos Basic Fighting Energy a su Makuhita").
  - Los Pokémon bajados a la banca seguidos van en una enumeración, y las cartas repetidas se cuentan ("a dos Frillish").
  - Una carta jugada se cuenta con sus efectos tras dos puntos ("juega Lillie's Determination: devuelve tres cartas al mazo y roba ocho cartas").
  - Una búsqueda en el mazo seguida de barajar se cuenta como "busca X" (o "usa Ultra Ball para buscar a Riolu en su mazo").
  - Se omiten: barajar el mazo cuando hay otros efectos, la carta de premio que va a la mano, las cartas que se descartan con un Pokémon derribado, el "Is now in the Active Spot" ya dicho por un Switch, y las listas de más de tres cartas.
  - Los efectos que afectan al rival van con su propio sujeto ("..., mientras que DrCompiler manda de vuelta siete cartas al mazo y se lleva cuatro cartas").
- **Referencias.**
  - "su Mega Lucario ex" cuando el dueño es el sujeto, "el Makuhita de DrCompiler" si es del rival.
  - Pronombres cuando la carta se acaba de nombrar: "con Fighting Gong se hace con Riolu **y lo pone** en la banca", "busca Lillie's Determination... **la juega** de inmediato".
  - A veces "su rival" en lugar del nombre.
- **Corrección.**
  - Concordancia de número ("una carta" / "tres cartas", "un mulligan", "su tercer premio").
  - Contracciones ("al", "del").
  - Enumeraciones con "y" / "e".
  - Mayúscula al principio de cada frase (también tras "!"), "¡" y "!" emparejados, y punto final.

**Cobertura.** Todos los tipos de línea de la gramática tienen traducción, incluido el desglose del daño ("160 de daño (130 de base y 30 más de Premium Power Pro)"), la debilidad y la resistencia, el veneno en la revisión entre turnos, las curaciones, el efecto Tera, las herramientas activadas, el daño anulado, los contadores de daño, la elección de ataque ("Night Joker (eligiendo Shred)"), el tiempo agotado y todos los finales.

**Fidelidad.** El narrador solo cuenta lo que dice el log:
- Si una línea no dice de quién es un Pokémon, se nombra sin posesivo, para no suponer el dueño.
- Si el log no trae la línea final, el ganador se deduce solo si alguien ha tomado los seis premios. Si no, se dice que el registro no recoge el desenlace.

## Pruebas

Se han traducido con tres semillas los 19 logs de `logs_tcg_live/` y los dos del material, sin errores. Los textos se han revisado a mano y también automáticamente: sin marcadores sin rellenar, "de el", dobles espacios ni puntuación duplicada. Los logs de `logs_de_error/` se rechazan con su error, salvo `log_e_5_ok.txt`, que es correcto y se traduce.


## Correcciones de la gramática de la PL1

Al revisar la PL1 el profesor indicó que el analizador de Pokémon rechazaba el nombre `ÈricTwo`, no reconocía dos finales de partida y rechazaba 2 de sus 14 partidas. Se han corregido en `gramaticas/PokemonTCG.g4` (y regenerado el analizador de `gramaticas/`):

| Problema | Causa | Corrección |
|---|---|---|
| Nombres con letras como `È`, `Ñ` o `ç` se rechazaban | `ID: [á-úa-zA-Z0-9_]+` solo admitía vocales acentuadas en minúscula | `ID: [\p{L}\p{N}_]+`: cualquier letra o dígito Unicode |
| Finales no previstos se rechazaban | `endSection` solo tenía los 8 motivos vistos en nuestros logs, pero el juego escribe siempre `[motivo]. [jugador] wins.` con un motivo libre | Nueva alternativa `otherEndReason playerName WINS DOT`, que acepta cualquier motivo |

El traductor reconoce por palabras clave los motivos nuevos más probables (mazo del rival agotado, tiempo agotado...) y, si no encaja ninguno, cita el motivo del log: «¡La victoria es para X! El registro da como motivo «...»». Comprobado con los 19 logs (mismas retransmisiones que antes con la misma semilla), los 6 de `logs_de_error` (los 5 erróneos se siguen rechazando) y logs modificados con `ÈricTwo`, `ÑandúÇö`, `Opponent's deck ran out of cards.`, `Opponent ran out of time.`, `Opponent's time ran out.`, y un motivo inventado. La batería de la PL1 (`testBateria`) sigue dando 19/19 y `mainPokemon` rechaza los logs erróneos.

## Limitaciones

- Solo hay un estilo (retransmisión) y un idioma (castellano).
- El traductor no conoce los efectos de las cartas: cuenta lo que dice el log, así que no explica por qué pasa algo (por ejemplo, por qué un Pokémon recibe daño).
- Las cartas robadas por el rival casi nunca aparecen en el log (solo "drew a card"), así que solo se cuentan.
- Los turnos con muchas acciones dan párrafos largos: se agrupa, pero no se resume más allá de lo descrito.
- El pronombre de las cartas de entrenador ("la juega") supone que se habla de "la carta"; los Pokémon van en masculino ("queda envenenado").
- Al usar la gramática de la PL1, los nombres de cartas son una lista cerrada: un log con cartas que no estén en ella se rechaza en el análisis léxico.
