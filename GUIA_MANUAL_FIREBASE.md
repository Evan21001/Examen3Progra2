# 🔧 Configuración Manual de Firebase (5 minutos)

Aunque no puedo configurar Firebase automáticamente (requiere tu cuenta de Google), aquí tienes una guía **súper rápida** paso a paso:

## ⚡ Pasos Rápidos (5 minutos)

### 1️⃣ Abre Firebase Console
👉 **https://console.firebase.google.com/**

### 2️⃣ Crea Proyecto (30 segundos)
- Haz clic en **"Agregar proyecto"** o **"Create a project"**
- Nombre: `Virtual Movie Rental` (o el que prefieras)
- **Desactiva** Google Analytics (opcional, para ir más rápido)
- Haz clic en **"Crear proyecto"**

### 3️⃣ Agrega App Android (1 minuto)
- Haz clic en el **icono de Android** (robot verde 🟢)
- **Package name**: `com.virtualmovierental.app` ⚠️ **EXACTO, copia y pega**
- Apodo: (déjalo vacío o pon "Virtual Movie Rental")
- Haz clic en **"Registrar app"**

### 4️⃣ Descarga google-services.json (10 segundos)
- Haz clic en **"Descargar google-services.json"**
- El archivo se descarga automáticamente

### 5️⃣ Reemplaza el Archivo (10 segundos)
- Ve a tu carpeta de **Descargas**
- Copia el archivo `google-services.json`
- Pégalo en: `C:\Users\evant\OneDrive\Escritorio\Progra2Final2025\app\`
- **Reemplaza** el archivo existente

### 6️⃣ Habilita Servicios (1 minuto)
En Firebase Console:

**Authentication:**
- Menú lateral → **"Authentication"**
- Haz clic en **"Comenzar"**
- Pestaña **"Sign-in method"**
- Haz clic en **"Email/Password"**
- Activa el toggle
- Haz clic en **"Guardar"**

**Firestore:**
- Menú lateral → **"Firestore Database"**
- Haz clic en **"Crear base de datos"**
- Selecciona **"Comenzar en modo de prueba"**
- Elige una ubicación (la más cercana)
- Haz clic en **"Habilitar"**

### 7️⃣ Recompila la App (1 minuto)
```powershell
cd "C:\Users\evant\OneDrive\Escritorio\Progra2Final2025"
$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
.\gradlew.bat clean assembleDebug --no-daemon
```

### 8️⃣ Reinstala en el Emulador (10 segundos)
```powershell
$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
& $adb -s emulator-5556 install -r "app\build\outputs\apk\debug\app-debug.apk"
& $adb -s emulator-5556 shell am start -n com.virtualmovierental.app/.MainActivity
```

## ✅ ¡Listo!

Después de estos pasos, el error desaparecerá y podrás:
- ✅ Registrar usuarios
- ✅ Iniciar sesión
- ✅ Ver películas
- ✅ Rentar películas
- ✅ Ver reportes (si eres admin)

## 🎯 Resumen Visual

```
1. https://console.firebase.google.com/
   ↓
2. "Agregar proyecto" → Nombre → Crear
   ↓
3. Icono Android → Package: com.virtualmovierental.app → Registrar
   ↓
4. Descargar google-services.json
   ↓
5. Pegar en app/ (reemplazar)
   ↓
6. Habilitar Authentication y Firestore
   ↓
7. Recompilar y reinstalar
```

## ⚠️ Si Tienes Problemas

**Error: "Package name already exists"**
- Usa un nombre de proyecto diferente en Firebase

**Error: "API key not valid" después de reemplazar**
- Asegúrate de haber reemplazado el archivo correctamente
- Verifica que el package name sea exactamente `com.virtualmovierental.app`
- Recompila la aplicación

**No puedo descargar google-services.json**
- Asegúrate de haber completado el paso 3 (agregar app Android)
- Verifica que el package name sea correcto

---

**Tiempo total estimado: 5 minutos** ⏱️

