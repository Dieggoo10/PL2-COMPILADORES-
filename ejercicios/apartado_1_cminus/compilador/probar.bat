@echo off
rem Compila todas las baterías de prueba y deja los .s en la carpeta salida\
cd /d "%~dp0"
call cminus.bat ..\pruebas_cminus salida
call cminus.bat ..\pruebas_semanticas salida
call cminus.bat ..\pruebas_ampliaciones salida
call cminus.bat pruebas_propias salida
