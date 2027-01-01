@echo off
REM Compiles and runs the JUnit tests
cd /d "%~dp0"
call build.bat
if errorlevel 1 (pause & exit /b 1)
set "JUNIT=lib\junit-platform-console-standalone-1.10.2.jar"
if exist out-test rmdir /s /q out-test
mkdir out-test
javac -encoding UTF-8 -cp "out;%JUNIT%" -d out-test test\cafe\*.java
if errorlevel 1 (echo Test build failed. & pause & exit /b 1)
java -jar "%JUNIT%" execute -cp "out;out-test" --scan-classpath out-test --disable-banner --disable-ansi-colors --details-theme=ascii
pause
