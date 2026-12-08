#!/bin/sh
# Ejecuta el compilador de C-:  sh cminus.sh [-tabla] [-O0] fichero.c [salida.s]
#                               sh cminus.sh [-tabla] [-O0] carpeta [carpeta_salida]
DIR="$(cd "$(dirname "$0")" && pwd)"
java -cp "$DIR/clases:$DIR/../../../bin/antlr-4.13.2-complete.jar" Compilador "$@"
