@echo off
title Instalador Automatico MySQL (Root Sem Senha)

:: 1. Solicita permissao de Administrador automaticamente se nao tiver
net session >nul 2>&1
if %errorLevel% neq 0 (
    echo Solicitando permissao de Administrador...
    powershell -Command "Start-Process '%~f0' -Verb RunAs"
    exit /b
)

echo [1/5] Baixando e instalando o MySQL via winget...
winget install Oracle.MySQL --accept-package-agreements --accept-source-agreements

echo [2/5] Localizando a pasta de instalacao do MySQL...
set "MYSQL_BIN="
for /f "delims=" %%i in ('dir /b /s "C:\Program Files\MySQL\mysqld.exe" 2^>nul') do set "MYSQL_BIN=%%~dpi"

if "%MYSQL_BIN%"=="" (
    echo ERRO: Nao foi possivel encontrar o mysqld.exe. Verifique se o winget concluiu a instalacao.
    pause
    exit /b
)

cd /d "%MYSQL_BIN%"
echo Pasta encontrada: %MYSQL_BIN%

echo [3/5] Parando e removendo servicos antigos do MySQL...
net stop MySQL80 >nul 2>&1
net stop mysql >nul 2>&1
mysqld --remove MySQL80 >nul 2>&1
mysqld --remove mysql >nul 2>&1

echo [4/5] Limpando pastas de dados antigas e inicializando SEM senha...
for /d %%d in ("C:\ProgramData\MySQL\MySQL Server*") do rmdir /s /q "%%d\Data" >nul 2>&1
for /d %%d in ("C:\Program Files\MySQL\MySQL Server*") do rmdir /s /q "%%d\data" >nul 2>&1

mysqld --initialize-insecure --console

echo [5/5] Registrando e iniciando o servico do Windows...
mysqld --install mysql
net start mysql

echo.
echo ========================================================
echo CONCLUIDO! Conectando ao MySQL como root sem senha...
echo ========================================================
mysql -u root
pause
