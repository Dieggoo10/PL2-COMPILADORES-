#!/bin/sh
# Traduce un log de partida a retransmision:  sh traducir.sh log.txt [-semilla N] [-o salida.txt]
DIR="$(cd "$(dirname "$0")" && pwd)"
java -cp "$DIR/clases:$DIR/../../../bin/antlr-4.13.2-complete.jar" Traductor "$@"
