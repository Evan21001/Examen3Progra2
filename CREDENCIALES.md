# Credenciales de Acceso - Virtual Movie Rental

## Usuario Normal

### Credenciales de Login:
- **Correo Electrónico**: `evan.duarte@example.com`
- **Contraseña**: `EvanDuarte2025`

### Datos del Perfil:
- **Nombre Completo**: `Evan Duarte`
- **Edad**: `25`
- **Número de Tarjeta de Crédito**: `4532-1234-5678-9010`
- **Rol**: `Usuario` (por defecto)

---

## Usuario Administrador

### Credenciales de Login:
- **Correo Electrónico**: `evan.duarte.admin@example.com`
- **Contraseña**: `AdminEvan2025`

### Datos del Perfil:
- **Nombre Completo**: `Evan Duarte`
- **Edad**: `30`
- **Número de Tarjeta de Crédito**: `4532-9876-5432-1098`
- **Rol**: `Administrador` (se asigna automáticamente al registrarse con este email)

---

## Instrucciones de Uso

### 1. Registrar Usuario Normal

1. Abre la aplicación en el emulador
2. En la pantalla de Login, haz clic en "¿No tienes cuenta? Regístrate aquí"
3. Completa el formulario con:
   - Correo: `evan.duarte@example.com`
   - Contraseña: `EvanDuarte2025`
   - Nombre Completo: `Evan Duarte`
   - Edad: `25`
   - Tarjeta de Crédito: `4532-1234-5678-9010`
4. Haz clic en "Registrarse"

### 2. Registrar Usuario Administrador

1. Registra el usuario administrador con:
   - Correo: `evan.duarte.admin@example.com`
   - Contraseña: `AdminEvan2025`
   - Nombre Completo: `Evan Duarte`
   - Edad: `30`
   - Tarjeta de Crédito: `4532-9876-5432-1098`

2. **IMPORTANTE**: Este usuario se creará automáticamente como Administrador
   - Al registrarse con el email `evan.duarte.admin@example.com`, el sistema automáticamente le asignará el rol de "Administrador"
   - No necesitas hacer nada adicional, solo registrarse con ese email específico

### 3. Iniciar Sesión

Una vez registrado, puedes iniciar sesión con:
- Correo: `evan.duarte@example.com` o `evan.duarte.admin@example.com`
- Contraseña: `EvanDuarte2025` o `AdminEvan2025`

---

## Funcionalidades por Rol

### Usuario Normal
- Ver perfil de usuario
- Ver lista de películas
- Rentar películas
- Ver sus propias rentas (en el perfil)

### Usuario Administrador
- Todas las funcionalidades de usuario normal
- **Reporte de Rentas**: Ver todas las rentas de todos los usuarios
- Acceso completo a la información de rentas

---

## Nota Importante

⚠️ **Estas credenciales son solo para pruebas locales.**

Si vas a usar la aplicación en producción:
- Cambia las contraseñas por contraseñas seguras
- Usa correos electrónicos reales
- No uses números de tarjeta de crédito reales en desarrollo

---

## Datos de Prueba Adicionales

### Otros Usuarios de Ejemplo:

**Usuario 2:**
- Correo: `evan.duarte2@example.com`
- Contraseña: `Evan2025`
- Nombre: `Evan Duarte Segundo`
- Edad: `22`

**Usuario 3:**
- Correo: `evan.duarte3@example.com`
- Contraseña: `Duarte2025`
- Nombre: `Evan Duarte Tercero`
- Edad: `28`

---

## Solución de Problemas

### No puedo iniciar sesión
- Verifica que el usuario esté registrado primero
- Asegúrate de que las credenciales sean correctas
- Verifica que la base de datos local esté funcionando

### No veo la opción de Reporte de Rentas
- Verifica que el usuario tenga el rol "Administrador" en la base de datos local
- Cierra sesión y vuelve a iniciar sesión
- Verifica que el campo `role` en la base de datos sea exactamente `"Administrador"` (con mayúscula)
- Usa `AdminHelper.convertirUsuarioAAdministrador()` para convertir el usuario

### Error al registrarse
- Verifica que el email no esté ya registrado
- Asegúrate de que todos los campos estén completos
- Verifica que la base de datos local esté funcionando correctamente

