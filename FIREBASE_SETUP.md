# Configuración de Firebase

## Pasos para configurar Firebase en este proyecto

1. **Crear un proyecto en Firebase Console**
   - Ve a [Firebase Console](https://console.firebase.google.com/)
   - Crea un nuevo proyecto o selecciona uno existente

2. **Agregar una aplicación Android**
   - En la configuración del proyecto, haz clic en "Agregar app" y selecciona Android
   - Ingresa el nombre del paquete: `com.virtualmovierental.app`
   - Descarga el archivo `google-services.json`

3. **Colocar el archivo en el proyecto**
   - Coloca el archivo `google-services.json` descargado en la carpeta `app/`
   - El archivo debe estar en: `app/google-services.json`

4. **Habilitar servicios de Firebase**
   - **Authentication**: 
     - Ve a Authentication > Sign-in method
     - Habilita "Email/Password"
   
   - **Cloud Firestore**:
     - Ve a Firestore Database
     - Crea una base de datos en modo de prueba
     - Las reglas iniciales pueden ser:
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

5. **Crear un usuario Administrador**
   - Registra un usuario normalmente desde la aplicación
   - Ve a Firestore Database en Firebase Console
   - Encuentra la colección `users`
   - Localiza el documento del usuario que quieres hacer administrador
   - Edita el campo `role` y cámbialo de "Usuario" a "Administrador"

## Nota de Seguridad

El archivo `google-services.json` contiene información sensible y está incluido en `.gitignore` para evitar que se suba al repositorio. Asegúrate de agregar tu propio archivo antes de compilar la aplicación.

