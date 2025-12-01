\# API RESTful de Libros 📚



Proyecto desarrollado en \*\*Java 17 + Spring Boot\*\* que expone una \*\*API RESTful\*\* para gestionar libros (CRUD completo), dockerizada y conectada a una base de datos \*\*MySQL\*\* también en contenedor.



\## 1. Arquitectura general



\- \*\*Backend:\*\* Spring Boot 3 (Java 17)

\- \*\*Base de datos:\*\* MySQL 8 en contenedor Docker

\- \*\*Comunicación:\*\* JDBC + JPA/Hibernate

\- \*\*Contenedores:\*\*

&nbsp; - `mysql-sisdb2025` (MySQL)

&nbsp; - `api-libros` (API REST)

\- \*\*Red Docker:\*\* `sisdb-net`

\- \*\*Volumen Docker:\*\* `sisdb-data` (persistencia de MySQL)



\## 2. Endpoints REST principales



Base URL (en local):



```text

http://localhost:8001/api/v1/libros

2.1. Listar todos los libros

GET /api/v1/libros



Respuesta 200 OK: lista de libros



2.2. Buscar libro por ID

GET /api/v1/libros/{id}



200 OK: libro encontrado



404 Not Found: si no existe



2.3. Crear libro

POST /api/v1/libros



Body (JSON):



json

Copy code

{

&nbsp; "titulo": "Fahrenheit 451",

&nbsp; "autor": "Ray Bradbury",

&nbsp; "genero": "Ciencia ficción"

}

201 Created: libro creado



400 Bad Request: datos inválidos



2.4. Actualizar libro

PUT /api/v1/libros/{id}



Body (JSON): estructura igual a POST



200 OK / 201 Created: según implementación



404 Not Found: si el ID no existe



2.5. Eliminar libro

DELETE /api/v1/libros/{id}



204 No Content: eliminado



404 Not Found: si el ID no existe



3\. Configuración de la base de datos

La aplicación usa una base de datos MySQL llamada sisdb2025.



Credenciales utilizadas:



text

Copy code

DB\_HOST: mysql-sisdb2025

DB\_PORT: 3306

DB\_NAME: sisdb2025

DB\_USER: AppRoot

DB\_PASS: abcd

Hibernate está configurado con:



properties

Copy code

spring.jpa.hibernate.ddl-auto=update

spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect

4\. Cómo ejecutar TODO con Docker (sin Docker Compose)

4.1. Crear red y volumen

bash

Copy code

docker network create sisdb-net

docker volume create sisdb-data

4.2. Levantar MySQL

bash

Copy code

docker run -d --name mysql-sisdb2025 \\

&nbsp; --network sisdb-net \\

&nbsp; -e MYSQL\_ROOT\_PASSWORD=abcd \\

&nbsp; -e MYSQL\_DATABASE=sisdb2025 \\

&nbsp; -e MYSQL\_USER=AppRoot \\

&nbsp; -e MYSQL\_PASSWORD=abcd \\

&nbsp; -p 3307:3306 \\

&nbsp; -v sisdb-data:/var/lib/mysql \\

&nbsp; mysql:8.0

4.3. Construir la imagen de la API

Desde la raíz del proyecto:



bash

Copy code

mvn clean package

docker build -t api-libros:2.0 .

4.4. Levantar la API (conectada a MySQL)

bash

Copy code

docker run -d --name api-libros \\

&nbsp; --network sisdb-net \\

&nbsp; -p 8001:8001 \\

&nbsp; -e SPRING\_DATASOURCE\_URL=jdbc:mysql://mysql-sisdb2025:3306/sisdb2025 \\

&nbsp; -e SPRING\_DATASOURCE\_USERNAME=AppRoot \\

&nbsp; -e SPRING\_DATASOURCE\_PASSWORD=abcd \\

&nbsp; api-libros:2.0

4.5. Verificar contenedores

bash

Copy code

docker ps

Debes ver api-libros y mysql-sisdb2025 en ejecución.



5\. Colección Postman

Se incluye la colección LibrosAPI.postman\_collection.json con pruebas:



GET /api/v1/libros



POST /api/v1/libros



GET /api/v1/libros/{id}



PUT /api/v1/libros/{id}



DELETE /api/v1/libros/{id}



La colección está configurada con la variable:



text

Copy code

{{base\_url}} = http://localhost:8001

6\. Imagen en Docker Hub

La imagen de la API está publicada en Docker Hub:



text

Copy code

docker pull TU\_USUARIO\_DH/api-libros:2.0

Para ejecutarla sólo necesitas tener un contenedor MySQL compatible y conectar ambos a la misma red.



7\. Tecnologías utilizadas

Java 17



Spring Boot 3



Spring Data JPA



MySQL 8



Maven



Docker



8\. Autor

Nombre: Lenin Barrionuevo



Rol: Technical \& Commercial Strategist | Digital Solutions \& Ecommerce

