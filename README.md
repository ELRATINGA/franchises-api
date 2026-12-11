# Franchises API

API REST desarrollada con **Spring Boot** para la gestión de franquicias, sus respectivas sucursales y el inventario de productos de cada una.

## 📋 Precondiciones (Requisitos Previos)

Antes de ejecutar este proyecto en tu entorno local, asegúrate de descargar e instalar las siguientes herramientas:

1. **Git:**
   * Necesario para clonar el repositorio en tu máquina local.
   * Descárgalo desde [git-scm.com](https://git-scm.com/downloads).

2. **Java Development Kit (JDK):**
   * Se requiere **Java 17** o superior.
   * Puedes descargarlo desde [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) o utilizar una distribución abierta como [Adoptium Eclipse Temurin](https://adoptium.net/).
   * Asegúrate de tener configurada la variable de entorno `JAVA_HOME`.

3. **MySQL Server:**
   * Motor de base de datos relacional necesario para almacenar la información de franquicias, sucursales y productos.
   * Descárgalo desde el sitio oficial de [MySQL Community Downloads](https://dev.mysql.com/downloads/mysql/).
   * Durante la instalación, recuerda configurar y anotar tu usuario (por defecto `root`) y contraseña.

4. **Gestor de Base de Datos (Opcional pero recomendado):**
   * Se recomienda instalar **DBeaver** (o *MySQL Workbench*) para visualizar, crear y administrar la base de datos de manera gráfica.
   * Descarga la versión gratuita desde [DBeaver Community](https://dbeaver.io/download/).

5. **Cliente API (Opcional):**
   * Herramientas como **Postman**, **Insomnia** o la extensión *Thunder Client* en VS Code para probar los endpoints de la API.

## 📥 Descarga del Proyecto (Clonar Repositorio)

Abre una terminal (CMD, PowerShell, Git Bash o Terminal de Linux/Mac) en la carpeta donde deseas guardar el proyecto y sigue estos pasos:

1. **Clonar el repositorio desde GitHub:**
   ```bash
   git clone https://github.com/ELRATINGA/franchises-api.git
   ```

2. **Ingresar a la carpeta del proyecto:**
   ```bash
   cd franchises-api
   ```

## ⚙️ Configuración de la Base de Datos

1. Inicia el servicio de **MySQL** en tu equipo.
2. Abre **DBeaver** (o tu cliente SQL preferido) y conéctate a tu instancia local de MySQL (`localhost:3306`).
3. Crea una nueva base de datos para el proyecto ejecutando la siguiente consulta SQL:

   ```sql
   CREATE DATABASE franchises_db;
   ```

   *(Nota: Verifica el nombre exacto de la base de datos en el archivo `src/main/resources/application.properties` y ajústalo si es necesario).*

4. Abre el archivo `src/main/resources/application.properties` en el proyecto y verifica que las credenciales coincidan con las de tu entorno local:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/franchises_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
   spring.datasource.username=root
   spring.datasource.password=tu_contraseña_mysql
   spring.jpa.hibernate.ddl-auto=update
   ```

## 🚀 Despliegue en Entorno Local

Asegúrate de estar ubicado dentro de la carpeta `franchises-api` en tu terminal y ejecuta el proyecto utilizando el *Maven Wrapper* incluido (no necesitas tener Maven instalado globalmente):

* **En Windows (CMD / PowerShell):**
  ```bash
  .\mvnw.cmd spring-boot:run
  ```

* **En Linux / macOS / Git Bash:**
  ```bash
  chmod +x mvnw
  ./mvnw spring-boot:run
  ```

### Verificar el despliegue

Una vez que la consola muestre un mensaje similar a:
`Started FranchisesApplication in X.XXX seconds`

La API estará corriendo y lista para recibir peticiones en:
`http://localhost:8080`

## 🛠️ Estructura del Proyecto

El código fuente sigue una arquitectura en capas estándar de Spring Boot:

* `controller/`: Controladores REST (`FranchiseController`, `LocationController`, `ProductController`) que exponen los endpoints de la API.
* `service/`: Lógica de negocio de la aplicación.
* `repository/`: Interfaces de acceso a datos mediante Spring Data JPA.
* `entity/`: Entidades JPA mapeadas a las tablas de MySQL (`Franchise`, `Location`, `Product`).
* `dto/`: Objetos de transferencia de datos para las peticiones y respuestas (`FranchiseRequest`, `LocationRequest`, `ProductRequest`, `HighestStockResponse`).
* `exception/`: Manejo global de excepciones (`GlobalExceptionHandler`, `NotFoundException`).

## 📌 Endpoints Principales

A continuación se resumen los recursos principales disponibles en la API (revisar los controladores para rutas y parámetros exactos):

* **Franquicias (`/api/franchises`):** Creación y actualización de franquicias, así como consulta del producto con mayor stock por sucursal.
* **Sucursales (`/api/locations`):** Agregar nuevas sucursales a una franquicia existente y actualizar su nombre.
* **Productos (`/api/products`):** Agregar productos a una sucursal, eliminar productos, modificar su stock y actualizar su nombre.
