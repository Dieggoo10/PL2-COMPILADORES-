@echo off
rem Ejecuta el compilador de C-:  cminus [-tabla] [-O0] fichero.c [salida.s]
rem                               cminus [-tabla] [-O0] carpeta [carpeta_salida]
chcp 65001 >nul
set ANTLR=%~dp0..\..\..\bin\antlr-4.13.2-complete.jar
java -Dstdout.encoding=UTF-8 -cp "%~dp0clases;%ANTLR%" Compilador %*
