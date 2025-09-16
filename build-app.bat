@echo off
echo Cerrando procesos Java...
taskkill /F /IM java.exe >nul 2>&1
timeout /t 3 /nobreak >nul

echo Deteniendo demonios Gradle...
call gradlew --stop

echo Esperando liberacion de archivos...
timeout /t 2 /nobreak >nul

echo Compilando aplicacion...
call gradlew assembleDebug --rerun-tasks

echo.
if %ERRORLEVEL% EQU 0 (
    echo ✅ COMPILACION EXITOSA
    echo APK generado en: app\build\outputs\apk\debug\app-debug.apk
) else (
    echo ❌ ERROR EN COMPILACION
)

pause