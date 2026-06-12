@echo off
REM Car Rental System Quick Launcher
REM This script compiles and runs the application

cd /d "%~dp0"

echo Compiling Java files...
javac -d bin src\util\DBConnection.java src\model\*.java src\dao\*.java src\service\*.java src\main\CarRentalApp.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Compilation failed. Check your Java installation.
    pause
    exit /b 1
)

echo.
echo Starting Car Rental System...
echo.
java -cp "bin;lib\mysql-connector-j-9.6.0.jar" main.CarRentalApp

pause