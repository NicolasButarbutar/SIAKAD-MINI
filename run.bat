@echo off
echo =============================================
echo       SIAKAD MINI - SQLITE
echo =============================================

javac -d bin src\util\DatabaseConnection.java src\model\*.java src\repository\*.java src\service\*.java src\Main.java

if %errorlevel% neq 0 (
    echo Compile GAGAL!
    pause
    exit /b
)

echo Compile Berhasil.
echo Menjalankan program...
java -cp "bin;libs\sqlite-jdbc-3.46.1.0.jar" Main

pause