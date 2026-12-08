@echo off
rem Traduce un log de partida a retransmision:  traducir log.txt [-semilla N] [-o salida.txt]
chcp 65001 >nul
set ANTLR=%~dp0..\..\..\bin\antlr-4.13.2-complete.jar
java -Dstdout.encoding=UTF-8 -cp "%~dp0clases;%ANTLR%" Traductor %*
