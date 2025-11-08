# Instrucciones para Compilar y Ejecutar

## Opción 1: Usando Android Studio (Recomendado)

1. **Abrir el proyecto en Android Studio**
   - Abre Android Studio
   - Selecciona "Open" o "Open an Existing Project"
   - Navega a la carpeta `Progra2Final2025` y selecciónala

2. **Sincronizar el proyecto**
   - Android Studio detectará automáticamente que es un proyecto Gradle
   - Espera a que sincronice las dependencias (puede tomar varios minutos la primera vez)
   - Si aparece un error sobre `gradle-wrapper.jar`, Android Studio lo descargará automáticamente

3. **Configurar Firebase**
   - Asegúrate de tener el archivo `google-services.json` en la carpeta `app/`
   - Si no lo tienes, sigue las instrucciones en `FIREBASE_SETUP.md`
   - **Nota**: El archivo placeholder actual no funcionará para autenticación real

4. **Compilar el proyecto**
   - Ve a `Build > Make Project` o presiona `Ctrl+F9`
   - Espera a que termine la compilación

5. **Ejecutar la aplicación**
   - Conecta un dispositivo Android o inicia un emulador
   - Haz clic en el botón "Run" (▶️) o presiona `Shift+F10`
   - Selecciona el dispositivo donde quieres ejecutar la app

## Opción 2: Usando Gradle desde la línea de comandos

Si tienes Gradle instalado o Android SDK configurado:

```bash
# Navegar al directorio del proyecto
cd "C:\Users\evant\OneDrive\Escritorio\Progra2Final2025"

# Descargar el wrapper de Gradle (si no existe)
# Esto requiere tener Gradle instalado primero

# Compilar el proyecto
gradlew.bat assembleDebug

# Instalar en un dispositivo conectado
gradlew.bat installDebug
```

## Solución de Problemas

### Error: "google-services.json not found"
- Descarga el archivo `google-services.json` de Firebase Console
- Colócalo en la carpeta `app/`
- Sigue las instrucciones en `FIREBASE_SETUP.md`

### Error: "Gradle sync failed"
- Verifica que tienes conexión a internet
- Ve a `File > Settings > Build, Execution, Deployment > Gradle`
- Asegúrate de que "Use Gradle from" esté configurado correctamente

### Error: "SDK not found"
- Ve a `File > Settings > Appearance & Behavior > System Settings > Android SDK`
- Instala los SDKs requeridos (API 24 o superior)

### La aplicación se cierra al iniciar
- Verifica que Firebase esté configurado correctamente
- Revisa los logs en `Logcat` en Android Studio
- Asegúrate de que el archivo `google-services.json` sea válido

## Nota Importante

El archivo `google-services.json` actual es solo un placeholder. Para que la aplicación funcione completamente, necesitas:
1. Crear un proyecto en Firebase Console
2. Descargar el archivo `google-services.json` real
3. Reemplazar el archivo placeholder

