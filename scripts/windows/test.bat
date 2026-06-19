@echo off
setlocal
cd /d "%~dp0\..\.."

call scripts\windows\build.bat
if not exist build\test-classes mkdir build\test-classes
javac -encoding UTF-8 -cp build\classes -d build\test-classes src\test\java\com\hamaili\calculator\*.java
java -cp build\classes;build\test-classes com.hamaili.calculator.CalculatorEngineSmokeTest

endlocal
