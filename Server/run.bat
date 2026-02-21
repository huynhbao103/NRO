@echo off
echo ========================================
echo Starting Game Server...
echo ========================================
echo.
java -jar Server.jar
if errorlevel 1 (
    echo.
    echo ========================================
    echo ERROR: Failed to start game server!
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