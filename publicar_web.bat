@echo off
echo 1. Compilando KlexiFRONTEND...
call .\gradlew.bat :webApp:wasmJsBrowserDistribution
if %errorlevel% neq 0 (
    echo Error al compilar el frontend.
    pause
    exit /b %errorlevel%
)

echo 2. Reemplazando archivos en KlexiBack...
rmdir /s /q "C:\Users\lagat\AndroidStudioProjects\KlexiBack\src\main\resources\static"
mkdir "C:\Users\lagat\AndroidStudioProjects\KlexiBack\src\main\resources\static"
xcopy /E /I /Y "webApp\build\dist\wasmJs\productionExecutable\*" "C:\Users\lagat\AndroidStudioProjects\KlexiBack\src\main\resources\static\"

echo 3. Subiendo actualizacion a Render...
cd /d "C:\Users\lagat\AndroidStudioProjects\KlexiBack"
git add .
git commit -m "Actualizar frontend web"
git push

echo Listo! Render actualizara la web en 2 minutos.
pause