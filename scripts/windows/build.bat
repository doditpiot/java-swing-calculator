@echo off
setlocal
cd /d "%~dp0\..\.."

if not exist build\classes mkdir build\classes
javac -encoding UTF-8 -d build\classes src\main\java\com\hamaili\calculator\*.java

echo Build finished: build\classes
endlocal
