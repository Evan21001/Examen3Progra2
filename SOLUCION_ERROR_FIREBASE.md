# Solución: Error "API key not valid"

## Problema
El error "An internal error has occurred. [API key not valid. Please pass a valid API key.]" ocurre porque el archivo `google-services.json` actual es solo un placeholder con una API key inválida.

## Solución: Configurar Firebase Correctamente

### Paso 1: Crear un Proyecto en Firebase

1. **Ve a Firebase Console**
   - Abre tu navegador y ve a: https://console.firebase.google.com/
   - Inicia sesión con tu cuenta de Google

2. **Crear un nuevo proyecto**
   - Haz clic en "Agregar proyecto" o "Create a project"
   - Ingresa un nombre para el proyecto (ej: "Virtual Movie Rental")
   - Haz clic en "Continuar" o "Continue"
   - Opcionalmente, desactiva Google Analytics si no lo necesitas
   - Haz clic en "Crear proyecto" o "Create project"
   - Espera a que se cree el proyecto (puede tardar unos segundos)

### Paso 2: Agregar una Aplicación Android

1. **En la pantalla de bienvenida del proyecto**
   - Verás iconos para diferentes plataformas (iOS, Android, Web)
   - Haz clic en el icono de **Android** (el robot verde)

2. **Configurar la aplicación Android**
   - **Nombre del paquete Android**: Ingresa exactamente: `com.virtualmovierental.app`
   - **Apodo de la app** (opcional): Puedes dejarlo vacío o poner "Virtual Movie Rental"
   - **Certificado de firma SHA-1** (opcional): Déjalo vacío por ahora
   - Haz clic en "Registrar app" o "Register app"

3. **Descargar google-services.json**
   - Firebase te mostrará instrucciones
   - Haz clic en "Descargar google-services.json" o "Download google-services.json"
   - El archivo se descargará a tu carpeta de descargas

### Paso 3: Reemplazar el Archivo Placeholder

1. **Localizar el archivo descargado**
   - Ve a tu carpeta de descargas
   - Busca el archivo `google-services.json`

2. **Reemplazar el archivo en el proyecto**
   - Copia el archivo `google-services.json` descargado
   - Navega a: `C:\Users\evant\OneDrive\Escritorio\Progra2Final2025\app\`
   - **Reemplaza** el archivo `google-services.json` existente con el nuevo archivo
   - Asegúrate de que el archivo se llame exactamente `google-services.json`

### Paso 4: Habilitar Servicios de Firebase

1. **Habilitar Authentication**
   - En Firebase Console, ve a "Authentication" en el menú lateral
   - Haz clic en "Comenzar" o "Get started"
   - Ve a la pestaña "Sign-in method"
   - Haz clic en "Email/Password"
   - Activa "Email/Password" (toggle)
   - Haz clic en "Guardar" o "Save"

2. **Habilitar Firestore Database**
   - En Firebase Console, ve a "Firestore Database" en el menú lateral
   - Haz clic en "Crear base de datos" o "Create database"
   - Selecciona "Comenzar en modo de prueba" o "Start in test mode"
   - Selecciona una ubicación (elige la más cercana a ti)
   - Haz clic en "Habilitar" o "Enable"
   - Espera a que se cree la base de datos

3. **Configurar Reglas de Firestore (Opcional pero Recomendado)**
   - En Firestore Database, ve a la pestaña "Reglas" o "Rules"
   - Reemplaza las reglas con:
   ```
   rules_version = '2';
   service cloud.firestore {
     match /databases/{database}/documents {
       match /{document=**} {
         allow read, write: if request.auth != null;
       }
     }
   }
   ```
   - Haz clic en "Publicar" o "Publish"

### Paso 5: Recompilar la Aplicación

1. **Recompilar el proyecto**
   ```powershell
   cd "C:\Users\evant\OneDrive\Escritorio\Progra2Final2025"
   $env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
   $env:ANDROID_SDK_ROOT = "$env:LOCALAPPDATA\Android\Sdk"
   .\gradlew.bat clean assembleDebug --no-daemon
   ```

2. **Reinstalar en el emulador**
   ```powershell
   $adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
   & $adb -s emulator-5556 install -r "app\build\outputs\apk\debug\app-debug.apk"
   ```

3. **Ejecutar la aplicación**
   ```powershell
   & $adb -s emulator-5556 shell am start -n com.virtualmovierental.app/.MainActivity
   ```

## Verificar que el Archivo es Válido

El archivo `google-services.json` válido debe tener esta estructura:

```json
{
  "project_info": {
    "project_number": "123456789012",
    "project_id": "tu-proyecto-firebase",
    "storage_bucket": "tu-proyecto-firebase.appspot.com"
  },
  "client": [
    {
      "client_info": {
        "mobilesdk_app_id": "1:123456789012:android:abcdef1234567890",
        "android_client_info": {
          "package_name": "com.virtualmovierental.app"
        }
      },
      "oauth_client": [
        {
          "client_id": "...",
          "client_type": 3
        }
      ],
      "api_key": [
        {
          "current_key": "AIzaSy..." // Esta debe ser una clave real que empiece con AIzaSy
        }
      ],
      "services": {
        "appinvite_service": {
          "other_platform_oauth_client": [
            {
              "client_id": "...",
              "client_type": 3
            }
          ]
        }
      }
    }
  ],
  "configuration_version": "1"
}
```

**Diferencias clave:**
- El `project_number` debe ser un número real (12 dígitos)
- El `project_id` debe ser el nombre real de tu proyecto
- El `current_key` debe empezar con `AIzaSy` y ser mucho más largo
- Debe tener `oauth_client` con datos reales

## Solución Rápida (Resumen)

1. Ve a https://console.firebase.google.com/
2. Crea un proyecto nuevo
3. Agrega una app Android con package name: `com.virtualmovierental.app`
4. Descarga `google-services.json`
5. Reemplaza el archivo en `app/google-services.json`
6. Habilita Authentication (Email/Password)
7. Habilita Firestore Database
8. Recompila y reinstala la aplicación

## ¿Necesitas Ayuda?

Si tienes problemas en algún paso, verifica:
- ✅ Que el package name sea exactamente `com.virtualmovierental.app`
- ✅ Que el archivo `google-services.json` esté en la carpeta `app/`
- ✅ Que hayas habilitado Authentication y Firestore
- ✅ Que hayas recompilado la aplicación después de reemplazar el archivo

