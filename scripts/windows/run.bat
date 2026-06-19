@echo off
setlocal
cd /d "%~dp0\..\.."

if not exist build\classes call scripts\windows\build.bat
java -cp build\classes com.hamaili.calculator.Main

endlocal
