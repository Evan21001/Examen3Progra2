# 🔧 Convertir Usuario a Administrador (Versión Local)

## Método 1: Usando AdminHelper (Recomendado)

### Desde el código de la aplicación:

```kotlin
import com.virtualmovierental.app.util.AdminHelper

// En cualquier parte de tu código donde tengas acceso al Context
AdminHelper.convertirUsuarioAAdministrador(
    context = this,
    email = "evan.duarte.admin@example.com"
) { success, message ->
    if (success) {
        println("✓ $message")
    } else {
        println("✗ $message")
    }
}
```

## Método 2: Usando ADB (Línea de comandos)

### Paso 1: Verificar que el usuario existe

```powershell
$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
& $adb -s emulator-5554 shell "run-as com.virtualmovierental.app sqlite3 databases/virtual_movie_rental_database \"SELECT id, email, role FROM users WHERE email='evan.duarte.admin@example.com';\""
```

### Paso 2: Actualizar el rol

```powershell
$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
& $adb -s emulator-5554 shell "run-as com.virtualmovierental.app sqlite3 databases/virtual_movie_rental_database \"UPDATE users SET role='Administrador' WHERE email='evan.duarte.admin@example.com';\""
```

### Paso 3: Verificar el cambio

```powershell
& $adb -s emulator-5554 shell "run-as com.virtualmovierental.app sqlite3 databases/virtual_movie_rental_database \"SELECT email, role FROM users WHERE email='evan.duarte.admin@example.com';\""
```

## Método 3: Usando un visor de base de datos

1. **Descarga DB Browser for SQLite** (gratis): https://sqlitebrowser.org/

2. **Extrae la base de datos del emulador:**
   ```powershell
   $adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
   & $adb -s emulator-5554 pull /data/data/com.virtualmovierental.app/databases/virtual_movie_rental_database .
   ```

3. **Abre la base de datos** con DB Browser for SQLite

4. **Ve a la tabla `users`**

5. **Encuentra el usuario** con email `evan.duarte.admin@example.com`

6. **Edita el campo `role`** y cámbialo de `Usuario` a `Administrador`

7. **Guarda los cambios**

8. **Vuelve a subir la base de datos** (opcional, solo si modificaste directamente):
   ```powershell
   & $adb -s emulator-5554 push virtual_movie_rental_database /data/data/com.virtualmovierental.app/databases/
   ```

## Método 4: Script Automatizado

He creado un script PowerShell que hace todo automáticamente:

```powershell
.\convertir_a_admin.ps1 -Email "evan.duarte.admin@example.com"
```

## Verificar que funcionó

1. **Cierra sesión** en la aplicación
2. **Vuelve a iniciar sesión** con el usuario administrador
3. **Ve al menú principal**
4. **Deberías ver** la opción "Reporte de Rentas"

## Notas Importantes

- ⚠️ El email debe ser exacto (case-sensitive)
- ⚠️ El rol debe ser exactamente `"Administrador"` (con mayúscula)
- ⚠️ Después de cambiar el rol, cierra sesión y vuelve a iniciar sesión
- ⚠️ Si no ves los cambios, reinicia la aplicación

