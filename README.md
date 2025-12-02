# API Libros RESTful – Spring Boot + Docker

Este proyecto implementa una API RESTful para la gestión de libros, desarrollada utilizando Spring Boot, estructurada bajo buenas prácticas de arquitectura (controladores, servicios y repositorios), y completamente preparada para ejecutarse mediante Docker sin necesidad de docker-compose.  
Incluye además una colección de Postman lista para pruebas funcionales.

## 1. Tecnologías utilizadas

- Java 17 (o versión especificada en tu entorno)  
- Spring Boot  
- Maven  
- Docker  
- JUnit (pruebas unitarias)  
- Postman (pruebas de API)

## 2. Requisitos previos

Asegúrese de contar con lo siguiente instalado en su equipo:

- JDK 17 o superior  
- Maven 3.8+  
- Docker Engine  
- Cualquier cliente REST (Postman recomendado)

## 3. Estructura general del proyecto

```
├── Dockerfile
├── HELP.md
├── README.md
├── pom.xml
├── postman/
│   └── Libros API.postman_collection.json
└── src/
    ├── main/
    │   ├── java/com/espe/test/test/
    │   │   ├── controllers/
    │   │   ├── model/entities/
    │   │   ├── repositories/
    │   │   └── services/
    │   └── resources/application.properties
    └── test/
```

## 4. Ejecución local (sin Docker)

### 4.1. Compilación y empaquetado

```bash
mvn clean package
```

### 4.2. Ejecución del servicio

```bash
mvn spring-boot:run
```

La API quedará disponible en:

```
http://localhost:8080
```

## 5. Ejecución con Docker

### 5.1. Construir la imagen

```bash
docker build -t api-libros-restful:1.0 .
```

### 5.2. Ejecutar el contenedor

```bash
docker run -d --name api-libros -p 8080:8080 api-libros-restful:1.0
```

### 5.3. Verificar el estado del contenedor

```bash
docker ps
```

## 6. Endpoints principales

- GET /api/libros  
- GET /api/libros/{id}  
- POST /api/libros  
- PUT /api/libros/{id}  
- DELETE /api/libros/{id}

## 7. Colección de Postman

La carpeta `postman/` incluye:

- Libros API.postman_collection.json

Para utilizarla:

1. Abrir Postman.  
2. Seleccionar Import.  
3. Cargar el archivo .json.

## 8. Pruebas unitarias

Para ejecutar las pruebas:

```bash
mvn test
```

## 9. Buenas prácticas incorporadas

- Separación por capas  
- Uso de modelos de dominio  
- Preparado para BD  
- Dockerfile optimizado  
- .gitignore configurado  
- Colección Postman versionada

## 10. Futuras mejoras sugeridas

- Base de datos con docker-compose  
- Swagger  
- Manejo global de excepciones  
- Autenticación JWT  
- CI/CD con GitHub Actions

## 11. Licencia

Uso académico y profesional libre.
