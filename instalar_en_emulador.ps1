# Script para compilar e instalar la aplicación en el emulador

Write-Host "═══════════════════════════════════════════════════════════════" -ForegroundColor Cyan
Write-Host "  COMPILANDO E INSTALANDO APLICACIÓN" -ForegroundColor Yellow
Write-Host "═══════════════════════════════════════════════════════════════`n" -ForegroundColor Cyan

# Configurar variables de entorno
$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
$env:ANDROID_SDK_ROOT = "$env:LOCALAPPDATA\Android\Sdk"

# Verificar dispositivos conectados
Write-Host "Verificando dispositivos conectados..." -ForegroundColor Cyan
$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
$devices = & $adb devices 2>&1 | Select-Object -Skip 1 | Where-Object { $_ -match "device$" }

if (-not $devices) {
    Write-Host "`n✗ No hay dispositivos conectados" -ForegroundColor Red
    Write-Host "  Por favor, inicia un emulador o conecta un dispositivo`n" -ForegroundColor Yellow
    exit 1
}

Write-Host "✓ Dispositivos encontrados:" -ForegroundColor Green
$devices | ForEach-Object { Write-Host "  $_" -ForegroundColor White }

# Obtener el primer dispositivo
$deviceId = ($devices[0] -split "\s+")[0]
Write-Host "`nUsando dispositivo: $deviceId`n" -ForegroundColor Cyan

# Compilar
Write-Host "Compilando aplicación..." -ForegroundColor Cyan
Write-Host "(Esto puede tardar varios minutos la primera vez)`n" -ForegroundColor Gray

.\gradlew.bat assembleDebug --no-daemon

if ($LASTEXITCODE -ne 0) {
    Write-Host "`n✗ Error al compilar la aplicación" -ForegroundColor Red
    exit 1
}

# Verificar que el APK existe
if (-not (Test-Path "app\build\outputs\apk\debug\app-debug.apk")) {
    Write-Host "`n✗ APK no encontrado después de la compilación" -ForegroundColor Red
    exit 1
}

Write-Host "`n✓ Compilación exitosa`n" -ForegroundColor Green

# Instalar
Write-Host "Instalando aplicación en el dispositivo..." -ForegroundColor Cyan
& $adb -s $deviceId install -r "app\build\outputs\apk\debug\app-debug.apk"

if ($LASTEXITCODE -ne 0) {
    Write-Host "`n✗ Error al instalar la aplicación" -ForegroundColor Red
    exit 1
}

Write-Host "`n✓ Aplicación instalada exitosamente`n" -ForegroundColor Green

# Ejecutar
Write-Host "Ejecutando aplicación..." -ForegroundColor Cyan
& $adb -s $deviceId shell am start -n com.virtualmovierental.app/.MainActivity

Write-Host "`n═══════════════════════════════════════════════════════════════" -ForegroundColor Cyan
Write-Host "  ✓ APLICACIÓN INSTALADA Y EJECUTADA" -ForegroundColor Green
Write-Host "═══════════════════════════════════════════════════════════════`n" -ForegroundColor Cyan
Write-Host "La aplicación Virtual Movie Rental debería estar abierta ahora.`n" -ForegroundColor White

