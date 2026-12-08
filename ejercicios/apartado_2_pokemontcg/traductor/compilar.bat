@echo off
rem Genera el analizador con ANTLR (gramatica de la PL1, sin cambios) y compila el traductor (Windows).
rem Hace falta un JDK (java y javac en el PATH).
setlocal
cd /d "%~dp0"
set ANTLR=%~dp0..\..\..\bin\antlr-4.13.2-complete.jar
java -jar "%ANTLR%" -visitor -Xexact-output-dir -o generado ..\gramaticas\PokemonTCG.g4 || goto error
if not exist clases mkdir clases
javac -encoding UTF-8 -cp "%ANTLR%" -d clases generado\*.java *.java ..\gramaticas\astPokemon.java ..\gramaticas\constructorAst.java ..\gramaticas\erroresPokemon.java || goto error
echo Traductor listo. Uso: traducir log.txt [-semilla N] [-o salida.txt]
exit /b 0
:error
echo Ha fallado la compilacion del traductor.
exit /b 1
