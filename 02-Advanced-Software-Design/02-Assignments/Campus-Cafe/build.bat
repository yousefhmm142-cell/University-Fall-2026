@echo off
REM Compiles the application into out\
cd /d "%~dp0"
if exist out rmdir /s /q out
mkdir out
javac -encoding UTF-8 -sourcepath src -d out src\cafe\Main.java
if errorlevel 1 (echo Build failed. & exit /b 1)
echo Build finished.
