# ⚡ Solución Rápida: Error "API key not valid"

## El Problema
El error "An internal error has occurred. [API key not valid. Please pass a valid API key.]" ocurre porque el archivo `google-services.json` actual es solo un placeholder.

## Solución en 5 Pasos

### 1️⃣ Ir a Firebase Console
Abre: https://console.firebase.google.com/

### 2️⃣ Crear Proyecto
- Haz clic en "Agregar proyecto"
- Nombre: "Virtual Movie Rental" (o el que prefieras)
- Sigue los pasos hasta crear el proyecto

### 3️⃣ Agregar App Android
- Haz clic en el icono de Android (robot verde)
- **Package name**: `com.virtualmovierental.app` (¡exactamente así!)
- Haz clic en "Registrar app"
- **Descarga** el archivo `google-services.json`

### 4️⃣ Reemplazar el Archivo
- Copia el archivo descargado
- Pégalo en: `C:\Users\evant\OneDrive\Escritorio\Progra2Final2025\app\`
- **Reemplaza** el archivo existente

### 5️⃣ Habilitar Servicios
En Firebase Console:
- **Authentication** → Activa "Email/Password"
- **Firestore Database** → Crea base de datos en modo de prueba

### 6️⃣ Recompilar
```powershell
cd "C:\Users\evant\OneDrive\Escritorio\Progra2Final2025"
$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
.\gradlew.bat clean assembleDebug --no-daemon
```

### 7️⃣ Reinstalar
```powershell
$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
& $adb -s emulator-5556 install -r "app\build\outputs\apk\debug\app-debug.apk"
& $adb -s emulator-5556 shell am start -n com.virtualmovierental.app/.MainActivity
```

## ✅ Listo!
Después de estos pasos, el error debería desaparecer y podrás registrar usuarios.

---

**Ver guía detallada en:** `SOLUCION_ERROR_FIREBASE.md`

