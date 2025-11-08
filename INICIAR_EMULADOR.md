# Iniciar Emulador e Instalar APK

## Emulador Iniciado

El emulador **Pixel_4** se está iniciando. Esto puede tardar 30-60 segundos.

## Verificar Estado del Emulador

Para verificar si el emulador está listo:

```powershell
$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
& $adb devices
```

Deberías ver algo como:
```
List of devices attached
emulator-5554    device
```

## Instalar la Aplicación

Una vez que el emulador esté listo (aparece como "device"), instala el APK:

```powershell
$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
& $adb install -r "app\build\outputs\apk\debug\app-debug.apk"
```

## Ejecutar la Aplicación

Después de instalar, puedes ejecutar la aplicación:

```powershell
$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
& $adb shell am start -n com.virtualmovierental.app/.MainActivity
```

## Emuladores Disponibles

Tienes dos emuladores disponibles:

1. **Pixel_4** - Actualmente iniciándose
2. **Medium_Phone_API_36** - Disponible para usar

Para iniciar el otro emulador:

```powershell
$emulator = "$env:LOCALAPPDATA\Android\Sdk\emulator\emulator.exe"
& $emulator -avd Medium_Phone_API_36
```

## Solución de Problemas

### El emulador no aparece en "adb devices"

- Espera más tiempo (puede tardar hasta 2 minutos)
- Verifica que el emulador se esté ejecutando (deberías ver una ventana)
- Cierra y reinicia el emulador si es necesario

### Error al instalar el APK

- Asegúrate de que el emulador esté completamente iniciado
- Verifica que el emulador aparezca en `adb devices`
- Intenta reiniciar el emulador

### El emulador se cierra

- Verifica que tengas suficiente RAM disponible
- Asegúrate de que HAXM o Hyper-V esté habilitado
- Intenta usar un emulador con menos recursos

