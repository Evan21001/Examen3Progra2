# Script para convertir un usuario en administrador usando ADB

param(
    [Parameter(Mandatory=$true)]
    [string]$Email
)

Write-Host "═══════════════════════════════════════════════════════════════" -ForegroundColor Cyan
Write-Host "  CONVERTIR USUARIO A ADMINISTRADOR" -ForegroundColor Yellow
Write-Host "═══════════════════════════════════════════════════════════════`n" -ForegroundColor Cyan

$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"

if (-not (Test-Path $adb)) {
    Write-Host "✗ ADB no encontrado" -ForegroundColor Red
    Write-Host "  Verifica que Android SDK esté instalado`n" -ForegroundColor Yellow
    exit 1
}

# Verificar dispositivos
$devices = & $adb devices 2>&1 | Select-Object -Skip 1 | Where-Object { $_ -match "device$" }
if (-not $devices) {
    Write-Host "✗ No hay dispositivos conectados" -ForegroundColor Red
    Write-Host "  Conecta un dispositivo o inicia un emulador`n" -ForegroundColor Yellow
    exit 1
}

$deviceId = ($devices[0] -split "\s+")[0]
Write-Host "Usando dispositivo: $deviceId`n" -ForegroundColor Cyan

# Verificar que el usuario existe
Write-Host "Verificando usuario..." -ForegroundColor Cyan
$userCheck = & $adb -s $deviceId shell "run-as com.virtualmovierental.app sqlite3 databases/virtual_movie_rental_database \"SELECT email, role FROM users WHERE email='$Email';\""

if (-not $userCheck -or $userCheck -eq "") {
    Write-Host "✗ Usuario no encontrado: $Email" -ForegroundColor Red
    Write-Host "  Asegúrate de que el usuario esté registrado primero`n" -ForegroundColor Yellow
    exit 1
}

Write-Host "Usuario encontrado:" -ForegroundColor Green
Write-Host "  $userCheck`n" -ForegroundColor White

# Actualizar el rol
Write-Host "Convirtiendo a Administrador..." -ForegroundColor Cyan
$result = & $adb -s $deviceId shell "run-as com.virtualmovierental.app sqlite3 databases/virtual_movie_rental_database \"UPDATE users SET role='Administrador' WHERE email='$Email';\""

if ($LASTEXITCODE -eq 0) {
    Write-Host "✓ Usuario convertido a Administrador exitosamente`n" -ForegroundColor Green
    
    # Verificar el cambio
    Write-Host "Verificando cambio..." -ForegroundColor Cyan
    $updatedUser = & $adb -s $deviceId shell "run-as com.virtualmovierental.app sqlite3 databases/virtual_movie_rental_database \"SELECT email, role FROM users WHERE email='$Email';\""
    Write-Host "Estado actual:" -ForegroundColor Green
    Write-Host "  $updatedUser`n" -ForegroundColor White
    
    Write-Host "═══════════════════════════════════════════════════════════════" -ForegroundColor Cyan
    Write-Host "  ✓ PROCESO COMPLETADO" -ForegroundColor Green
    Write-Host "═══════════════════════════════════════════════════════════════`n" -ForegroundColor Cyan
    Write-Host "Próximos pasos:" -ForegroundColor Yellow
    Write-Host "1. Cierra sesión en la aplicación" -ForegroundColor White
    Write-Host "2. Vuelve a iniciar sesión con: $Email" -ForegroundColor White
    Write-Host "3. Deberías ver la opción 'Reporte de Rentas' en el menú`n" -ForegroundColor White
} else {
    Write-Host "✗ Error al convertir usuario" -ForegroundColor Red
    Write-Host "  Código de error: $LASTEXITCODE`n" -ForegroundColor Yellow
    exit 1
}

