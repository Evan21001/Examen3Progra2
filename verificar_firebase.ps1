# Script para verificar si google-services.json es válido

Write-Host "Verificando archivo google-services.json..." -ForegroundColor Cyan
Write-Host ""

$filePath = "app\google-services.json"

if (-not (Test-Path $filePath)) {
    Write-Host "✗ ERROR: El archivo google-services.json no existe en app/" -ForegroundColor Red
    Write-Host "  Necesitas descargarlo de Firebase Console" -ForegroundColor Yellow
    exit 1
}

Write-Host "✓ Archivo encontrado: $filePath" -ForegroundColor Green

try {
    $json = Get-Content $filePath -Raw | ConvertFrom-Json
    
    # Verificar estructura básica
    if (-not $json.project_info) {
        Write-Host "✗ ERROR: El archivo no tiene project_info" -ForegroundColor Red
        exit 1
    }
    
    if (-not $json.client) {
        Write-Host "✗ ERROR: El archivo no tiene client" -ForegroundColor Red
        exit 1
    }
    
    # Verificar project_id
    $projectId = $json.project_info.project_id
    if ($projectId -eq "virtual-movie-rental-placeholder") {
        Write-Host "✗ ADVERTENCIA: Este es el archivo placeholder" -ForegroundColor Yellow
        Write-Host "  Necesitas descargar el archivo real de Firebase Console" -ForegroundColor Yellow
        exit 1
    }
    
    # Verificar API key
    $apiKey = $json.client[0].api_key[0].current_key
    if ($apiKey -like "AIzaSyPlaceholder*" -or $apiKey.Length -lt 30) {
        Write-Host "✗ ERROR: La API key parece ser un placeholder" -ForegroundColor Red
        Write-Host "  API key encontrada: $($apiKey.Substring(0, [Math]::Min(20, $apiKey.Length)))..." -ForegroundColor Yellow
        exit 1
    }
    
    # Verificar package name
    $packageName = $json.client[0].android_client_info.package_name
    if ($packageName -ne "com.virtualmovierental.app") {
        Write-Host "✗ ERROR: El package name no coincide" -ForegroundColor Red
        Write-Host "  Esperado: com.virtualmovierental.app" -ForegroundColor Yellow
        Write-Host "  Encontrado: $packageName" -ForegroundColor Yellow
        exit 1
    }
    
    Write-Host "✓ Estructura del archivo válida" -ForegroundColor Green
    Write-Host "✓ Project ID: $projectId" -ForegroundColor Green
    Write-Host "✓ Package Name: $packageName" -ForegroundColor Green
    Write-Host "✓ API Key: $($apiKey.Substring(0, [Math]::Min(20, $apiKey.Length)))..." -ForegroundColor Green
    Write-Host ""
    Write-Host "✓ El archivo google-services.json parece ser válido!" -ForegroundColor Green
    Write-Host ""
    
}
catch {
    Write-Host "✗ ERROR: No se pudo leer el archivo JSON" -ForegroundColor Red
    Write-Host "  Error: $_" -ForegroundColor Yellow
    exit 1
}

