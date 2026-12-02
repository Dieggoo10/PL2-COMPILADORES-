@echo off
rem Genera el analizador con ANTLR y compila el compilador de C- (Windows).
rem Hace falta un JDK (java y javac en el PATH).
setlocal
cd /d "%~dp0"
set ANTLR=%~dp0..\..\..\bin\antlr-4.13.2-complete.jar
java -jar "%ANTLR%" -visitor -no-listener -o generado CMinus.g4 || goto error
if not exist clases mkdir clases
javac -encoding UTF-8 -cp "%ANTLR%" -d clases generado\*.java *.java || goto error
echo Compilador listo. Uso: cminus fichero.c [salida.s]
exit /b 0
:error
echo Ha fallado la compilacion del compilador.
exit /b 1
