#!/bin/sh
# Genera el analizador con ANTLR y compila el compilador de C- (macOS / Linux).
# Hace falta un JDK (java y javac en el PATH).
cd "$(dirname "$0")" || exit 1
ANTLR=../../../bin/antlr-4.13.2-complete.jar
java -jar "$ANTLR" -visitor -no-listener -o generado CMinus.g4 || exit 1
mkdir -p clases
javac -encoding UTF-8 -cp "$ANTLR" -d clases generado/*.java *.java || exit 1
echo "Compilador listo. Uso: sh cminus.sh fichero.c [salida.s]"
