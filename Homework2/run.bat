@echo off
REM 
cd /d "%~dp0"
if exist out rmdir /s /q out
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
if errorlevel 1 (del sources.txt & exit /b 1)
del sources.txt
java -cp out app.Main
