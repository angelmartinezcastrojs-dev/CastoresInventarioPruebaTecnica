# Proyecto de Gestión de Inventario para grupo Castores


## Tecnologías y Herramientas

*   **IDE utilizado:** IntelliJ IDEA
*   **Lenguaje de programación:** Java 17
*   **DBMS:** MySQL 9.7.0 LTS 
*   **DOCKER** V 29.2.0
*   **Framework:** Spring Boot 4.1.0

---

## Pasos para correr la aplicación

Sigue estos pasos para configurar y ejecutar el proyecto en tu entorno local:

###  Configuración de la Base de Datos
1.  Tener **MySQL** instalado y corriendo.
    
   * o puedes crear y correr en docker 
        ```properties
       docker run --name mysql-inventario \
       -p 3306:3306 \
       -e MYSQL_ROOT_PASSWORD=root \
       -e MYSQL_DATABASE=inventario_db \
       -e MYSQL_USER=tu_usuario_docker \
       -e MYSQL_PASSWORD=tu_contrasena_docker \
       -d mysql:9.7.0
       ```

2.  Crea una base de datos llamada `inventario_db`.
    *   Puedes usar el script qu esta en `SCRIPTS/inventario_db.sql` para crear la base de datos, o correr el proyecto, que ya esta configurado con Hibernate que está configurado para actualizar las tablas automáticamente (`spring.jpa.hibernate.ddl-auto=update`).
3.  Verifica las credenciales en el archivo `src/main/resources/application.properties`:
    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/inventario_db
    spring.datasource.username=usuario
    spring.datasource.password=contrasena
    ```



### Correr la aplicación
Se puedes ejecutar la aplicación desde el IDE haciendo click en boton de play verde que aparece en la parte superior cuando estas en el archivo ```InventarioApplication.java```

**En Windows (PowerShell/CMD):**
```powershell
./mvnw.cmd spring-boot:run
```

**En Linux/Mac:**
```bash
./mvnw spring-boot:run
```

### Acceder a la aplicación
Una vez que la aplicación esté corriendo, abre tu navegador y dirígete a:
`http://localhost:8080`

### Nota
La aplicación al momento de corre crea un usuario administrador y un usuario de tipo almacenista al ejecutarse por primera vez. (es necesario tener la base de datos vacía para que todo salga bien)
```properties
Rol rolAdmin = new Rol();
rolAdmin.setNombreRol("ADMIN");
rolRepository.save(rolAdmin);

Rol rolAlmacenista = new Rol();
rolAlmacenista.setNombreRol("ALMACENISTA");
rolRepository.save(rolAlmacenista);

Usuario admin = new Usuario();
admin.setNombre("Jefe de Almacén");
admin.setCorreo("admin@empresa.com");
admin.setContrasena(passwordEncoder.encode("admin123"));
admin.setEstatus(1);
admin.setRol(rolAdmin);
usuarioRepository.save(admin);

Usuario almacenista = new Usuario();
almacenista.setNombre("Operador de Turno");
almacenista.setCorreo("operador@empresa.com");
almacenista.setContrasena(passwordEncoder.encode("opera123"));
almacenista.setEstatus(1);
almacenista.setRol(rolAlmacenista);
usuarioRepository.save(almacenista);
```