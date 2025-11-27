# Proyecto App Móvil con Backend Node.js y PostgreSQL

Este proyecto es una implementación de un sistema de registro y autenticación de usuarios. Consiste en una aplicación nativa Android (Kotlin) que se comunica con una API REST (Node.js/Express) y almacena datos, incluyendo imágenes de perfil codificadas en Base64, en una base de datos relacional (PostgreSQL).

## Tecnologías Utilizadas

* **Cliente Móvil:** Android Nativo (Kotlin) con Retrofit y ViewBinding.
* **Backend:** Node.js con Express (Patrón MVC).
* **Base de Datos:** PostgreSQL (Contenedor Docker).
* **Protocolo de Imágenes:** Serialización Base64.

## Estructura del Proyecto

* `/backend-proyecto`: Código fuente del servidor API REST.
* `/ProyectoApp`: Código fuente de la aplicación Android (Android Studio).
* `/database`: Contiene el script SQL (`backup_proyecto.sql`) para restaurar la estructura y datos.

---

## Instrucciones de Instalación y Ejecución

Para ejecutar este proyecto, se neceista tener instalado:
* Node.js
* Docker Desktop
* Android Studio

### Paso 1: Configurar la Base de Datos

1.  Ejecutar un contenedor de PostgreSQL (o usar instalación local).
    ```bash
    docker run --name proyecto_app -e POSTGRES_PASSWORD=12345 -p 5432:5432 -d postgres
    ```
2.  Restaura la base de datos utilizando el archivo ubicado en `/database/backup_proyecto.sql`. Puede usar **pgAdmin4** (Tools -> Restore) o ejecutar el script manualmente para crear la tabla `usuarios`.

*Nota: La configuración de conexión por defecto está en `backend-proyecto/config/db.js` (User: postgres, Pass: 12345).*

### Paso 2: Iniciar el Backend

1.  Abrir una terminal y navegar a la carpeta del backend:
    ```bash
    cd backend-proyecto
    ```
2.  Instalar las dependencias:
    ```bash
    npm install
    ```
3.  Iniciar el servidor:
    ```bash
    node index.js
    ```
    *Deberías ver: "Servidor corriendo en puerto 3000" y "Conectado exitosamente a PostgreSQL".*

### Paso 3: Configurar la Red 

Debido a que la aplicación corre en un dispositivo físico, es necesario configurar la dirección IP.

**Opción A: Dispositivo Físico**
1.  Conecta tu celular por USB y activa "Compartir internet vía USB".
2.  En tu PC, ejecuta `ipconfig` (Windows) y obtén la IP del adaptador Ethernet creado por el celular.
3.  Asegurarse de permitir el tráfico de `Node.js` en el **Firewall de Windows** (Redes Públicas y Privadas).

### Paso 4: Configurar y Ejecutar la App Android

1.  Abrir la carpeta `/ProyectoApp` en **Android Studio**.
2.  Navegar al archivo:
    `app/src/main/java/com/example/proyectoapp/api/RetrofitClient.kt`
3.  **IMPORTANTE:** Modificar la variable `BASE_URL` con la IP que obtuviste en el Paso 3.
    ```kotlin
    private const val BASE_URL = "http://TU_IP_AQUI:3000/api/"
    // Ejemplo: "[http://192.168.1.5:3000/api/](http://xxx.xxx.x.x:3000/api/)"
    ```
4.  Sincronizar el proyecto (Sync Gradle) y ejecutarlo en tu dispositivo.

---

## Funcionalidades

1.  **Registro:** Captura de foto con Cámara o Galería, conversión a Base64 y guardado en BD.
2.  **Login:** Autenticación contra PostgreSQL.
3.  **Perfil:** Recuperación y decodificación de la imagen desde la BD para mostrarla en pantalla.

##  Notas Adicionales

* **Permisos:** La aplicación solicita permisos de Cámara.
* **Imágenes:** El backend está configurado para aceptar payloads de hasta 50MB para soportar fotografías de alta resolución.

---
**Autor:** Miguel Andres Monroy Najera  
**Carne:** 202302407