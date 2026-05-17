@echo off
echo ============================================
echo   Compiling Student Record Management System
echo ============================================

if not exist out mkdir out
if not exist lib (
    echo ERROR: lib\ folder not found. Place mysql-connector-java.jar inside lib\
    pause
    exit /b 1
)

javac -cp ".;lib\*" -d out ^
  src\db\*.java ^
  src\model\*.java ^
  src\exception\*.java ^
  src\util\*.java ^
  src\dao\*.java ^
  src\service\*.java ^
  src\Main.java

if %ERRORLEVEL% == 0 (
    echo.
    echo ✅ Compilation successful! Run 'run.bat' to start.
) else (
    echo.
    echo ❌ Compilation failed. Check errors above.
)
pause
