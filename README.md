# Sistema de Gestión de Inventario - Grupo Castores

Este proyecto es una aplicación web para el control de inventario desarrollada para el Grupo Castores. Está construida utilizando **Spring Boot**, **Spring Security**, **Thymeleaf** para las vistas dinámicas, y **MySQL** como motor de base de datos.

---

##  Tecnologías y Requisitos Previos

Antes de comenzar, asegúrate de tener instalado lo siguiente:

- **Java Development Kit (JDK):** Versión 17 (Ej. Eclipse Temurin, Oracle JDK, etc.)
- **Maven:** Versión 3.8 o superior (opcional, ya que el proyecto incluye el Maven Wrapper `mvnw` y `mvnw.cmd`).
- **Base de Datos:** MySQL (Local, en la nube, o a través de Docker).
- **Docker & Docker Compose:** Opcional (pero altamente recomendado para una ejecución rápida y sin configuraciones complejas).
- **IDE Recomendado:** IntelliJ IDEA o VS Code (con la extensión de Java Pack).

---

## Cómo correr el proyecto

Tienes **dos opciones** principales para ejecutar este proyecto en tu entorno local. Elige la que mejor se adapte a tus herramientas:

### Opción 1: Ejecución Rápida con Docker Compose (Recomendada)
Esta opción levantará de manera automática tanto el servidor de base de datos MySQL como el backend de la aplicación Spring Boot en contenedores aislados, comunicados entre sí.

1. **Requisitos:** Asegúrate de tener Docker corriendo en tu sistema.
2. **Ejecutar contenedores:** Abre tu terminal en la raíz del proyecto y ejecuta:
   ```bash
   docker compose up -d --build
   ```
   *(Si usas una versión antigua de Docker, usa `docker-compose up -d --build`)*
3. **Listo:** La aplicación compilará automáticamente dentro de la imagen Docker y estará lista para usar en unos momentos.
4. **Para detener la aplicación:**
   ```bash
   docker compose down
   ```

---

### Opción 2: Ejecución Local Manual (IDE o Consola)
Esta opción es ideal para desarrollo y depuración en tiempo real. Primero configuraremos la base de datos y luego ejecutaremos la aplicación.

#### Paso 1: Levantar la Base de Datos (MySQL)
Puedes usar una instalación local de MySQL o levantar un contenedor rápido con Docker únicamente para la base de datos:

* **Si usas Docker para la base de datos:** Define primero la contraseña en una variable de entorno local (por ejemplo, `DB_PASSWORD`) y corre el siguiente comando para iniciar un contenedor de MySQL. No versiones credenciales reales:
  ```bash
  docker run --name mysql-inventario \
    -p 3306:3306 \
    -e MYSQL_ROOT_PASSWORD="$DB_PASSWORD" \
    -e MYSQL_DATABASE=inventario_db \
    -d mysql:9.7.0
  ```

* **Si usas MySQL instalado localmente:**
  1. Conéctate a tu servidor MySQL y crea una base de datos llamada `inventario_db`:
     ```sql
     CREATE DATABASE inventario_db;
     ```
  2. Si deseas importar el esquema de base de datos manualmente, puedes ejecutar el script SQL ubicado en:
     [SCRIPTS/inventario_db.sql](file:///c:/Users/darka/OneDrive/Documentos/Desarrollo%20de%20Software/java/inventario/inventario/SCRIPTS/inventario_db.sql)
     *(Nota: No es obligatorio importarlo de forma manual, ya que Hibernate creará y actualizará las tablas automáticamente al arrancar la aplicación).*

#### Paso 2: Verificar la configuración de credenciales
Abre el archivo [application.properties](file:///c:/Users/darka/OneDrive/Documentos/Desarrollo%20de%20Software/java/inventario/inventario/src/main/resources/application.properties) y asegúrate de que las credenciales de conexión coincidan con tu servidor MySQL local. Define el usuario y la contraseña mediante variables de entorno (`DB_USERNAME` y `DB_PASSWORD`) o marcadores locales equivalentes; las credenciales reales no deben versionarse:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/inventario_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=${DB_USERNAME:<DB_USERNAME>}
spring.datasource.password=${DB_PASSWORD:<DB_PASSWORD>}
```

#### Paso 3: Compilar y Ejecutar la Aplicación

* **Desde el IDE (IntelliJ IDEA / Eclipse):**
  1. Abre el proyecto en tu IDE como un proyecto Maven.
  2. Navega al archivo principal en [InventarioApplication.java](file:///c:/Users/darka/OneDrive/Documentos/Desarrollo%20de%20Software/java/inventario/inventario/src/main/java/com/DesTiCastores/inventario/InventarioApplication.java).
  3. Haz clic derecho y selecciona **Run 'InventarioApplication'** (o presiona el botón verde de "Play").

* **Desde la Consola (Usando Maven Wrapper):**
  Abre la terminal en la carpeta raíz del proyecto y ejecuta:

  * **En Windows (PowerShell/CMD):**
    ```powershell
    .\mvnw.cmd spring-boot:run
    ```
  * **En Linux/macOS:**
    ```bash
    chmod +x mvnw
    ./mvnw spring-boot:run
    ```

---

## Credenciales y Datos de Prueba Iniciales

Para facilitar la primera interacción, la aplicación tiene un inicializador automático de datos en [InventarioApplication.java](file:///c:/Users/darka/OneDrive/Documentos/Desarrollo%20de%20Software/java/inventario/inventario/src/main/java/com/DesTiCastores/inventario/InventarioApplication.java).

Si la base de datos se encuentra vacía al arrancar la aplicación, se crearán por defecto los roles `ADMIN` y `ALMACENISTA`, junto con usuarios de prueba. Configura sus credenciales localmente mediante variables de entorno o un mecanismo seguro equivalente; las credenciales reales no deben versionarse ni publicarse en este README:

| Nombre | Rol | Correo Electrónico (Usuario) | Contraseña | Estatus |
| :--- | :--- | :--- | :--- | :--- |
| **Jefe de Almacén** | `ADMIN` | `<APP_USERNAME>` | `<APP_PASSWORD>` | Activo (1) |
| **Operador de Turno** | `ALMACENISTA` | `<APP_USERNAME>` | `<APP_PASSWORD>` | Activo (1) |

> [!NOTE]
> Es sumamente recomendable iniciar la aplicación por primera vez con una base de datos vacía (o sin registros previos en las tablas de roles y usuarios) para que se ejecute correctamente la inserción de estos usuarios semilla.

---

##  Acceso a la Aplicación

Una vez que la aplicación esté corriendo, abre tu navegador web de preferencia y accede a:

* **Página de Inicio / Login:** [http://localhost:8080](http://localhost:8080)

En la interfaz de inicio de sesión, usa las credenciales que hayas configurado localmente para explorar los distintos permisos y paneles del sistema.
