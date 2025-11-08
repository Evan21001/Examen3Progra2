# Script para configurar Firebase automáticamente
# Requiere que el usuario esté autenticado en Firebase CLI

Write-Host "═══════════════════════════════════════════════════════════════" -ForegroundColor Cyan
Write-Host "  CONFIGURACIÓN AUTOMÁTICA DE FIREBASE" -ForegroundColor Yellow
Write-Host "═══════════════════════════════════════════════════════════════`n" -ForegroundColor Cyan

# Verificar si Firebase CLI está instalado
$firebaseCmd = Get-Command firebase -ErrorAction SilentlyContinue

if (-not $firebaseCmd) {
    Write-Host "Firebase CLI no está instalado." -ForegroundColor Yellow
    Write-Host "Instalando Firebase CLI..." -ForegroundColor Cyan
    
    # Verificar si npm está disponible
    $npmCmd = Get-Command npm -ErrorAction SilentlyContinue
    if (-not $npmCmd) {
        Write-Host "`n✗ ERROR: npm no está instalado." -ForegroundColor Red
        Write-Host "  Necesitas instalar Node.js primero:" -ForegroundColor Yellow
        Write-Host "  https://nodejs.org/" -ForegroundColor Cyan
        Write-Host "`nO puedes configurar Firebase manualmente:" -ForegroundColor Yellow
        Write-Host "  1. Ve a: https://console.firebase.google.com/" -ForegroundColor White
        Write-Host "  2. Crea un proyecto nuevo" -ForegroundColor White
        Write-Host "  3. Agrega app Android con package: com.virtualmovierental.app" -ForegroundColor White
        Write-Host "  4. Descarga google-services.json" -ForegroundColor White
        Write-Host "  5. Reemplaza el archivo en app/google-services.json`n" -ForegroundColor White
        exit 1
    }
    
    Write-Host "Instalando Firebase CLI globalmente..." -ForegroundColor Cyan
    npm install -g firebase-tools
    
    if ($LASTEXITCODE -ne 0) {
        Write-Host "`n✗ Error al instalar Firebase CLI" -ForegroundColor Red
        Write-Host "  Intenta manualmente: npm install -g firebase-tools" -ForegroundColor Yellow
        exit 1
    }
    
    Write-Host "✓ Firebase CLI instalado" -ForegroundColor Green
}

Write-Host "`nVerificando autenticación de Firebase..." -ForegroundColor Cyan

# Verificar si el usuario está autenticado
$firebaseUser = firebase login:list 2>&1
if ($LASTEXITCODE -ne 0 -or $firebaseUser -notmatch "@") {
    Write-Host "`n⚠ Necesitas autenticarte en Firebase CLI" -ForegroundColor Yellow
    Write-Host "  Ejecutando: firebase login" -ForegroundColor Cyan
    Write-Host "  Se abrirá una ventana del navegador para autenticarte...`n" -ForegroundColor White
    
    firebase login
    
    if ($LASTEXITCODE -ne 0) {
        Write-Host "`n✗ Error al autenticarse" -ForegroundColor Red
        exit 1
    }
}

Write-Host "`n✓ Autenticado en Firebase" -ForegroundColor Green

# Crear proyecto (esto requiere interacción del usuario)
Write-Host "`nCreando proyecto en Firebase..." -ForegroundColor Cyan
Write-Host "  Nombre del proyecto: virtual-movie-rental" -ForegroundColor White
Write-Host "  (Puedes cambiar el nombre si lo deseas)`n" -ForegroundColor Gray

# Intentar crear proyecto
# Nota: Esto puede requerir interacción manual
Write-Host "Ejecutando: firebase projects:create virtual-movie-rental" -ForegroundColor Cyan
firebase projects:create virtual-movie-rental

if ($LASTEXITCODE -ne 0) {
    Write-Host "`n⚠ No se pudo crear el proyecto automáticamente" -ForegroundColor Yellow
    Write-Host "  Puede que ya exista o necesites crearlo manualmente" -ForegroundColor White
    Write-Host "`nPasos manuales:" -ForegroundColor Cyan
    Write-Host "  1. Ve a: https://console.firebase.google.com/" -ForegroundColor White
    Write-Host "  2. Crea un proyecto nuevo" -ForegroundColor White
    Write-Host "  3. Agrega app Android con package: com.virtualmovierental.app" -ForegroundColor White
    Write-Host "  4. Descarga google-services.json" -ForegroundColor White
    Write-Host "  5. Reemplaza el archivo en app/google-services.json`n" -ForegroundColor White
    exit 1
}

Write-Host "`n✓ Proyecto creado" -ForegroundColor Green

# Descargar google-services.json
Write-Host "`nDescargando google-services.json..." -ForegroundColor Cyan
# Nota: Esto requiere conocer el project ID, que se obtiene después de crear el proyecto

Write-Host "`n⚠ IMPORTANTE: Necesitas completar estos pasos manualmente:" -ForegroundColor Yellow
Write-Host "  1. Ve a Firebase Console: https://console.firebase.google.com/" -ForegroundColor White
Write-Host "  2. Selecciona el proyecto 'virtual-movie-rental'" -ForegroundColor White
Write-Host "  3. Haz clic en el icono de Android" -ForegroundColor White
Write-Host "  4. Package name: com.virtualmovierental.app" -ForegroundColor White
Write-Host "  5. Descarga google-services.json" -ForegroundColor White
Write-Host "  6. Reemplaza el archivo en app/google-services.json`n" -ForegroundColor White

Write-Host "═══════════════════════════════════════════════════════════════" -ForegroundColor Cyan

