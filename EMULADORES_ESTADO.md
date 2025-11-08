# Estado de los Emuladores

## Emuladores Iniciados

Se están iniciando dos emuladores:

1. **Pixel_4** - Emulador Pixel 4
2. **Medium_Phone_API_36** - Emulador de teléfono medio con API 36

## Verificar Estado

Para verificar qué emuladores están conectados:

```powershell
$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
& $adb devices
```

## Instalar APK en un Emulador Específico

Si tienes múltiples emuladores, puedes especificar en cuál instalar:

```powershell
$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
# Instalar en el primer emulador
& $adb -s emulator-5554 install -r "app\build\outputs\apk\debug\app-debug.apk"

# O instalar en el segundo emulador
& $adb -s emulator-5556 install -r "app\build\outputs\apk\debug\app-debug.apk"
```

## Instalar en Todos los Emuladores

Para instalar en todos los emuladores conectados:

```powershell
$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
$devices = & $adb devices | Select-Object -Skip 1 | Where-Object { $_ -match "device$" } | ForEach-Object { ($_ -split "\s+")[0] }
foreach ($device in $devices) {
    Write-Host "Instalando en $device..."
    & $adb -s $device install -r "app\build\outputs\apk\debug\app-debug.apk"
}
```

## Ejecutar la Aplicación

Para ejecutar la aplicación en un emulador específico:

```powershell
$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
& $adb -s emulator-5554 shell am start -n com.virtualmovierental.app/.MainActivity
```

## Notas

- Los emuladores pueden tardar 30-60 segundos en iniciarse completamente
- Cada emulador consume recursos del sistema (RAM, CPU)
- Puedes cerrar emuladores que no estés usando para liberar recursos
- El nombre del dispositivo (emulator-5554, emulator-5556) puede variar

