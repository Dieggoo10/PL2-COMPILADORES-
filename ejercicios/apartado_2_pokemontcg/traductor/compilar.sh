#!/bin/sh
# Genera el analizador con ANTLR (gramatica de la PL1, sin cambios) y compila el traductor (macOS / Linux).
cd "$(dirname "$0")" || exit 1
ANTLR=../../../bin/antlr-4.13.2-complete.jar
java -jar "$ANTLR" -visitor -Xexact-output-dir -o generado ../gramaticas/PokemonTCG.g4 || exit 1
mkdir -p clases
javac -encoding UTF-8 -cp "$ANTLR" -d clases generado/*.java *.java \
    ../gramaticas/astPokemon.java ../gramaticas/constructorAst.java ../gramaticas/erroresPokemon.java || exit 1
echo "Traductor listo. Uso: sh traducir.sh log.txt [-semilla N] [-o salida.txt]"
