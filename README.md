# Virtual Movie Rental - Android Application

Aplicación Android desarrollada con Jetpack Compose para el alquiler virtual de películas.

## Características

### 1. Autenticación
- **Pantalla de Login**: Permite a los usuarios iniciar sesión con correo electrónico y contraseña
- **Registro**: Los usuarios pueden registrarse en la plataforma proporcionando:
  - Correo electrónico
  - Contraseña
  - Nombre completo
  - Edad
  - Número de tarjeta de crédito

### 2. Menú Principal
Una vez que el usuario ha iniciado sesión, se muestra un menú con las siguientes opciones:

#### a. Perfil de Usuario
Muestra la información del usuario:
- Nombre completo
- Edad
- Número de tarjeta de crédito
- Fotografía (si está disponible)
- Correo electrónico
- Rol (si es Administrador)

#### b. Lista de Películas
- Muestra una colección fija de películas almacenadas en Firestore
- Cada película incluye:
  - Título
  - Descripción
  - Año
  - Género
  - Calificación
  - Imagen

#### c. Botón Rentar
- Cada película en la lista tiene un botón "Rentar"
- Al hacer clic, se genera un registro de la película rentada con:
  - Fecha de inicio de la renta
  - Fecha de fin de la renta (7 días después)

### 3. Rol de Administrador
- Existe un tipo de usuario con el rol "Administrador"
- Los administradores tienen acceso a:

#### Reporte de Rentas
- Muestra todos los registros de películas rentadas
- Incluye información sobre:
  - El usuario que rentó la película
  - La fecha de renta (inicio y fin)
  - El título de la película
  - El correo electrónico del usuario

## Tecnologías Utilizadas

- **Jetpack Compose**: Para la interfaz de usuario
- **Firebase Authentication**: Para la autenticación de usuarios
- **Cloud Firestore**: Para el almacenamiento de datos
- **Navigation Compose**: Para la navegación entre pantallas
- **Material Design 3**: Para el diseño de la interfaz
- **Coil**: Para la carga de imágenes
- **Kotlin Coroutines**: Para operaciones asíncronas
- **ViewModel**: Para la gestión del estado de la UI

## Configuración del Proyecto

### Requisitos Previos
- Android Studio Hedgehog o superior
- JDK 8 o superior
- Cuenta de Firebase con proyecto configurado

### Pasos de Configuración

1. **Clonar el repositorio**
   ```bash
   git clone <url-del-repositorio>
   cd Progra2Final2025
   ```

2. **Configurar Firebase**
   - Crea un proyecto en [Firebase Console](https://console.firebase.google.com/)
   - Descarga el archivo `google-services.json`
   - Colócalo en el directorio `app/`
   - **Nota**: El archivo `google-services.json` está en `.gitignore` para evitar la exposición de datos sensibles

3. **Configurar Firestore**
   - En Firebase Console, habilita Cloud Firestore
   - Las películas se inicializarán automáticamente la primera vez que se ejecute la aplicación

4. **Crear un usuario Administrador**
   - Registra un usuario normalmente
   - En Firestore, ve a la colección `users`
   - Encuentra el documento del usuario
   - Cambia el campo `role` de "Usuario" a "Administrador"

5. **Compilar y ejecutar**
   - Abre el proyecto en Android Studio
   - Sincroniza las dependencias de Gradle
   - Ejecuta la aplicación en un dispositivo o emulador

## Estructura del Proyecto

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/virtualmovierental/app/
│   │   │   ├── data/              # Modelos de datos
│   │   │   ├── repository/        # Repositorios para acceso a datos
│   │   │   ├── viewmodel/         # ViewModels para gestión de estado
│   │   │   ├── ui/
│   │   │   │   ├── screens/       # Pantallas de la aplicación
│   │   │   │   └── theme/         # Tema y estilos
│   │   │   ├── navigation/        # Configuración de navegación
│   │   │   └── MainActivity.kt    # Actividad principal
│   │   └── res/                   # Recursos (strings, themes, etc.)
│   └── build.gradle.kts           # Configuración de dependencias
├── build.gradle.kts               # Configuración del proyecto
└── settings.gradle.kts            # Configuración de módulos
```

## Colección de Películas

La aplicación incluye una colección predefinida de películas que se inicializan automáticamente en Firestore:
- The Matrix
- Inception
- The Dark Knight
- Pulp Fiction
- Forrest Gump
- The Godfather

## Notas Importantes

- El archivo `google-services.json` no está incluido en el repositorio por razones de seguridad
- Asegúrate de agregar tu propio archivo `google-services.json` antes de compilar
- Las películas se crean automáticamente en Firestore la primera vez que se ejecuta la aplicación
- Los usuarios normales tienen el rol "Usuario" por defecto
- Para crear un administrador, modifica manualmente el campo `role` en Firestore

## Licencia

Este proyecto fue desarrollado como parte de un proyecto académico.

