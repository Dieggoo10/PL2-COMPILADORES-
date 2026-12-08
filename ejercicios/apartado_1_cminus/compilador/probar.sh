#!/bin/sh
# Compila todas las baterías de prueba y deja los .s en la carpeta salida/
cd "$(dirname "$0")" || exit 1
sh cminus.sh ../pruebas_cminus salida
sh cminus.sh ../pruebas_semanticas salida
sh cminus.sh ../pruebas_ampliaciones salida
sh cminus.sh pruebas_propias salida
