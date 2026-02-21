@echo off
echo ========================================
echo Starting Login.jar...
echo ========================================
echo.
java -jar Login.jar
if errorlevel 1 (
    echo.
    echo ========================================
    echo ERROR: Failed to start login server!
    echo.
    echo This server requires Java 17 or higher.
    echo Your current Java version:
    java -version 2>&1
    echo.
    echo Please install Java 17+ from:
    echo https://www.oracle.com/java/technologies/downloads/#java17
    echo ========================================
    pause
)