@echo off
if not exist bin mkdir bin
javac -d bin src\util\*.java src\model\*.java src\service\*.java src\Main.java
if %errorlevel% neq 0 (
    echo.
    echo Erro na compilacao.
    pause
    exit /b 1
)
echo Compilado com sucesso em \bin
