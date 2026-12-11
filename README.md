# Franchises API

API REST desarrollada con **Spring Boot** para la gestión de franquicias, sus respectivas sucursales y el inventario de productos de cada una.

## 📋 Precondiciones (Requisitos Previos)

Antes de ejecutar este proyecto en tu entorno local, asegúrate de contar con las siguientes herramientas según el método de despliegue que elijas:

### Opción A: Ejecución Tradicional (Local)
1. **Git:** Necesario para clonar el repositorio ([git-scm.com](https://git-scm.com/downloads)).
2. **Java Development Kit (JDK):** Se requiere **Java 17** o superior ([Adoptium Eclipse Temurin](https://adoptium.net/) o [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)). Asegúrate de tener configurada la variable `JAVA_HOME`.
3. **MySQL Server:** Motor de base de datos relacional ([MySQL Community Downloads](https://dev.mysql.com/downloads/mysql/)).
4. **Gestor de Base de Datos (Opcional):** Se recomienda **DBeaver** ([dbeaver.io](https://dbeaver.io/download/)) para administrar la base de datos gráficamente.

### Opción B: Ejecución con Docker (Recomendado / Plus)
1. **Git:** Para clonar el repositorio.
2. **Docker & Docker Compose:** Instala **Docker Desktop** ([docker.com](https://www.docker.com/products/docker-desktop/)). *Con esta opción no necesitas instalar Java, Maven ni MySQL manualmente en tu máquina.*

---

## 📥 Descarga del Proyecto (Clonar Repositorio)

Abre una terminal y ejecuta los siguientes comandos:

1. **Clonar el repositorio desde GitHub:**
   ```bash
   git clone https://github.com/ELRATINGA/franchises-api.git
   ```

2. **Ingresar a la carpeta del proyecto:**
   ```bash
   cd franchises-api
   ```

---

## 🐳 Despliegue con Docker

El proyecto está empaquetado mediante un `Dockerfile` multi-etapa y orquestado con `docker-compose.yml` para levantar tanto la API como la base de datos MySQL automáticamente.

1. Asegúrate de tener **Docker Desktop** abierto y corriendo.
2. En la raíz del proyecto (`franchises-api`), ejecuta:
   ```bash
   docker-compose up --build -d
   ```
   *(Este comando compilará la aplicación en Java, descargará la imagen de MySQL 8.0, creará la base de datos `franchises_db` y levantará ambos contenedores).*

3. Para verificar que los contenedores estén corriendo:
   ```bash
   docker ps
   ```

4. Para detener los contenedores y apagar el entorno:
   ```bash
   docker-compose down
   ```

---

## ⚙️ Despliegue Tradicional en Entorno Local (Sin Docker)

Si prefieres ejecutar la aplicación directamente en tu sistema operativo:

### 1. Configuración de la Base de Datos
1. Inicia el servicio de **MySQL** en tu equipo.
2. Abre **DBeaver** (o tu cliente SQL) y conéctate a `localhost:3306`.
3. Crea la base de datos ejecutando:
   ```sql
   CREATE DATABASE franchises_db;
   ```
4. Verifica que el archivo `src/main/resources/application.properties` coincida con tus credenciales locales:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/franchises_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
   spring.datasource.username=root
   spring.datasource.password=tu_contraseña_mysql
   spring.jpa.hibernate.ddl-auto=update
   ```

### 2. Ejecutar la Aplicación
Ubicado en la carpeta `franchises-api`, ejecuta el *Maven Wrapper* incluido:

* **En Windows (CMD / PowerShell):**
  ```bash
  .\mvnw.cmd spring-boot:run
  ```

* **En Linux / macOS / Git Bash:**
  ```bash
  chmod +x mvnw
  ./mvnw spring-boot:run
  ```

---

## ✅ Verificar el Despliegue

Independientemente del método elegido (Docker o Local), la API estará disponible y lista para recibir peticiones en:
`http://localhost:8080`

Puedes probar los endpoints utilizando **Postman**, **Insomnia** o **cURL**.

## 🛠️ Estructura del Proyecto

* `Dockerfile` & `docker-compose.yml`: Archivos de contenerización y orquestación de servicios.
* `controller/`: Controladores REST (`FranchiseController`, `LocationController`, `ProductController`).
* `service/`: Lógica de negocio de la aplicación.
* `repository/`: Interfaces de acceso a datos mediante Spring Data JPA.
* `entity/`: Entidades JPA mapeadas a las tablas de MySQL (`Franchise`, `Location`, `Product`).
* `dto/`: Objetos de transferencia de datos (`FranchiseRequest`, `LocationRequest`, `ProductRequest`, `HighestStockResponse`).
* `exception/`: Manejo global de excepciones (`GlobalExceptionHandler`, `NotFoundException`).

## 📌 Endpoints Principales

* **Franquicias (`/api/franchises`):** Creación y actualización de franquicias, así como consulta del producto con mayor stock por sucursal.
* **Sucursales (`/api/locations`):** Agregar nuevas sucursales a una franquicia existente y actualizar su nombre.
* **Productos (`/api/products`):** Agregar productos a una sucursal, eliminar productos, modificar su stock y actualizar su nombre.
