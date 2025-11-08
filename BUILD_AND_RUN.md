# Compilar y Ejecutar la Aplicación

## Pasos Rápidos

1. **Android Studio se está abriendo con el proyecto**
   - Espera a que Android Studio cargue completamente
   - El proyecto se abrirá automáticamente

2. **Sincronizar el proyecto**
   - Android Studio detectará automáticamente que es un proyecto Gradle
   - Espera a que sincronice las dependencias (puede tomar varios minutos la primera vez)
   - Si aparece un mensaje de sincronización, haz clic en "Sync Now"

3. **Configurar Firebase (IMPORTANTE)**
   - El archivo `google-services.json` actual es solo un placeholder
   - Para que la aplicación funcione, necesitas:
     - Crear un proyecto en [Firebase Console](https://console.firebase.google.com/)
     - Descargar el archivo `google-services.json` real
     - Reemplazar el archivo en `app/google-services.json`
   - Ver `FIREBASE_SETUP.md` para instrucciones detalladas

4. **Compilar el proyecto**
   - Ve a `Build > Make Project` o presiona `Ctrl+F9`
   - Espera a que termine la compilación
   - Si hay errores, revísalos en la ventana "Build"

5. **Ejecutar la aplicación**
   - Conecta un dispositivo Android o inicia un emulador
   - Haz clic en el botón "Run" (▶️) en la barra de herramientas
   - O presiona `Shift+F10`
   - Selecciona el dispositivo donde quieres ejecutar la app

## Notas Importantes

- **Primera compilación**: Puede tardar varios minutos mientras Gradle descarga todas las dependencias
- **Firebase**: Sin un `google-services.json` válido, la autenticación no funcionará
- **Emulador**: Si no tienes un dispositivo físico, puedes crear un emulador desde `Tools > Device Manager`

## Solución de Problemas

### Error: "Gradle sync failed"
- Verifica tu conexión a internet
- Ve a `File > Settings > Build, Execution, Deployment > Gradle`
- Asegúrate de que "Use Gradle from" esté configurado correctamente

### Error: "SDK not found"
- Ve a `File > Settings > Appearance & Behavior > System Settings > Android SDK`
- Instala los SDKs requeridos (API 24 o superior)

### La aplicación se cierra al iniciar
- Verifica que Firebase esté configurado correctamente
- Revisa los logs en `Logcat` en Android Studio
- Asegúrate de que el archivo `google-services.json` sea válido

