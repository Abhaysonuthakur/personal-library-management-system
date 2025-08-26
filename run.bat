@echo off
echo ====================================
echo  Personal Library Management System
echo ====================================
echo.
echo Compiling Java files...
javac *.java

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Compilation failed!
    echo Please check your Java installation and code.
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo Starting the application...
echo.
java Main

echo.
echo Application closed.
pause