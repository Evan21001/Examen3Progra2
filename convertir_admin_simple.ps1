# Script simplificado para convertir usuario a administrador

$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
$email = "evan.duarte.admin@example.com"
$device = "emulator-5554"

Write-Host "Convirtiendo usuario a Administrador..." -ForegroundColor Cyan

# Actualizar el rol
$updateQuery = "UPDATE users SET role='Administrador' WHERE email='$email';"
& $adb -s $device shell "run-as com.virtualmovierental.app sqlite3 databases/virtual_movie_rental_database '$updateQuery'"

if ($LASTEXITCODE -eq 0) {
    Write-Host "✓ Usuario convertido exitosamente" -ForegroundColor Green
    
    # Verificar
    $checkQuery = "SELECT email, role FROM users WHERE email='$email';"
    $result = & $adb -s $device shell "run-as com.virtualmovierental.app sqlite3 databases/virtual_movie_rental_database '$checkQuery'"
    Write-Host "Estado actual: $result" -ForegroundColor White
} else {
    Write-Host "Error al convertir usuario" -ForegroundColor Red
}

