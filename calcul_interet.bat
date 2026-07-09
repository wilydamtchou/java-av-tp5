@echo off
chcp 65001 >nul
REM Script Windows pour calculer 2%% d’un solde

IF "%~1"=="" (
    echo Usage: %~nx0 ^<solde^>
    exit /b 1
)

set solde=%~1

set /a interet=%solde%*2/100
echo L'intérêt est : %interet%
