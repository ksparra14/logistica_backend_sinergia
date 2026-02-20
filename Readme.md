📦 Logística - Proyecto Spring Boot

Nombre de la aplicación: logistica
Puerto por defecto: 8080
Base de datos: PostgreSQL

🔹 Tabla de Contenidos

Descripción

Tecnologías

Requisitos

Instalación

Configuración

Ejecución

Estructura del proyecto

Seguridad

Pruebas

Endpoints recomendados

Notas adicionales

🔹 Descripción

logistica es una aplicación backend desarrollada con Spring Boot 3.2.2 que permite gestionar operaciones logísticas con persistencia en PostgreSQL.

Cuenta con:

Gestión de datos mediante Spring Data JPA.

Seguridad mediante Spring Security + JWT.

Persistencia robusta con Hibernate.

Pruebas unitarias y de integración con JUnit 5 y Mockito.

🔹 Tecnologías

Java 17

Spring Boot 3.2.2

Spring Data JPA

Spring Security

JWT (JSON Web Tokens)

PostgreSQL

JUnit 5 + Mockito

Maven 4.x

🔹 Requisitos

Antes de ejecutar el proyecto, asegúrate de tener instalados:

Java 17 o superior

Maven 3.6+

PostgreSQL 12+

Git (opcional, para clonar el repositorio)

🔹 Instalación

Clonar el repositorio:

git clone <URL_DEL_REPOSITORIO>
cd logistica

Compilar el proyecto con Maven:

mvn clean install
🔹 Configuración

El archivo principal de configuración es application.properties:

spring.application.name=logistica
server.port=8080

# Configuración de PostgreSQL
spring.datasource.url=jdbc:postgresql://localhost:5432/logistica
spring.datasource.username=Karen
spring.datasource.password=root

# JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.properties.hibernate.jdbc.lob.non_contextual_creation=true
spring.jpa.database=postgresql

# JSON
spring.jackson.serialization.fail-on-empty-beans=false

# Logging
logging.level.org.hibernate=ERROR

⚠️ Asegúrate de crear la base de datos logistica en PostgreSQL antes de ejecutar la aplicación:

CREATE DATABASE logistica;
🔹 Ejecución

Ejecuta la aplicación usando Maven:

mvn spring-boot:run

O desde tu IDE favorito (IntelliJ, Eclipse, VS Code) ejecutando la clase principal:

com.logistica.LogisticaApplication

La aplicación estará disponible en:

http://localhost:8080
🔹 Estructura del proyecto
logistica
│
├─ src/main/java/com/logistica
│   ├─ controller      -> Controladores REST
│   ├─ service         -> Lógica de negocio
│   ├─ repository      -> Repositorios JPA
│   ├─ model           -> Entidades
│   ├─ security        -> Configuración de Spring Security y JWT
│   └─ LogisticaApplication.java
│
├─ src/main/resources
│   ├─ application.properties
│   └─ data.sql        -> Datos iniciales (opcional)
│
└─ pom.xml
🔹 Seguridad

JWT se utiliza para autenticación y autorización.

Se configuran filtros de seguridad para proteger rutas sensibles.

Ejemplo de endpoints seguros: /api/logistica/**

Endpoints públicos: /auth/login, /auth/register

🔹 Pruebas

Se utiliza JUnit 5 y Mockito para pruebas unitarias e integración.

Para ejecutar todas las pruebas:

mvn test
🔹 Endpoints recomendados
Método	Ruta	Descripción	Seguridad
POST	/auth/register	Registrar usuario	Público
POST	/auth/login	Iniciar sesión y obtener JWT	Público
GET	/api/logistica/items	Listar ítems logísticos	Privado
POST	/api/logistica/items	Crear ítem logístico	Privado
PUT	/api/logistica/items/{id}	Actualizar ítem	Privado
DELETE	/api/logistica/items/{id}	Eliminar ítem	Privado
🔹 Notas adicionales

El proyecto está preparado para persistencia automática con hibernate.ddl-auto=update, por lo que las tablas se crean al iniciar la aplicación.

Para producción, se recomienda cambiar ddl-auto a validate y configurar variables de entorno para credenciales de base de datos y JWT.

Configura el nivel de log según tus necesidades (INFO, DEBUG, ERROR).