@echo off
cd /d "%~dp0"
if not exist out\cafe\Main.class call build.bat
if errorlevel 1 (pause & exit /b 1)
java -cp out cafe.Main
pause
