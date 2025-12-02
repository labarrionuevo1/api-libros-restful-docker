# API Libros RESTful – Spring Boot + Docker (Versión Final)

Este proyecto implementa una API RESTful para la gestión de libros utilizando Java 17 y Spring Boot.
La solución está completamente contenerizada con Docker (sin docker-compose), conectada a un contenedor MySQL y lista para pruebas funcionales mediante Postman.

La imagen final ha sido publicada en Docker Hub y el código fuente se encuentra versionado en GitHub.

## 1. Tecnologías Utilizadas
- Java 17
- Spring Boot
- Maven
- MySQL 8 en Docker
- Docker Engine
- Postman
- Git + GitHub

## 2. Estructura del Proyecto
```
├── Dockerfile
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

## 3. Ejecución Local (sin Docker)
### Compilar y empaquetar
```
mvn clean
mvn package
```

### Ejecutar localmente
```
mvn spring-boot:run
```

API disponible en:
```
http://localhost:8080
```

## 4. Despliegue Docker (Configuración REAL del proyecto)
### 4.1. Compilar el JAR
```
mvn clean
mvn package
```

### 4.2. Construir la imagen Docker final
```
docker build -t api-libros:2.0 .
```

### 4.3. Ejecutar el contenedor de la API conectado a MySQL
```
docker run -d --name api-libros   --network sisdb-net   -p 8001:8001   -e SPRING_DATASOURCE_URL=jdbc:mysql://mysql-sisdb2025:3306/sisdb2025   -e SPRING_DATASOURCE_USERNAME=AppRoot   -e SPRING_DATASOURCE_PASSWORD=abcd   api-libros:2.0
```

### 4.4. Ver logs
```
docker logs -f api-libros
```

## 5. Publicación en Docker Hub
### Iniciar sesión
```
docker login
```

### Etiquetar imagen
```
docker image tag api-libros:2.0 leninb21/api-libros:2.0
```

### Subir a Docker Hub
```
docker push leninb21/api-libros:2.0
```

## 6. Endpoints REST Principales
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | /api/libros | Listar todos los libros |
| GET | /api/libros/{id} | Obtener libro por ID |
| POST | /api/libros | Crear libro |
| PUT | /api/v1/libros/{id} | Actualizar libro |
| DELETE | /api/v1/libros/{id} | Eliminar libro |

## 7. Colección Postman
Archivo incluido:
```
postman/Libros API.postman_collection.json
```
URL usada en contenedor:
```
http://localhost:8001/api/libros
```

## 8. Configuración Docker (Resumen)
| Elemento | Valor |
|----------|-------|
| Imagen API | api-libros:2.0 |
| Imagen Docker Hub | leninb21/api-libros:2.0 |
| Contenedor API | api-libros |
| Puerto API | 8001 → 8001 |
| Red Docker | sisdb-net |
| Contenedor MySQL | mysql-sisdb2025 |
| Base de datos | sisdb2025 |
| Usuario | AppRoot |
| Password | abcd |

## 9. Versionamiento con Git y GitHub
### Inicializar repositorio
```
git init
```

### Ver estatus
```
git status
```

### Crear .gitignore
```
notepad .gitignore
```

### Crear README.md
```
notepad README.md
```

### Conectar a GitHub
```
git remote add origin https://github.com/labarrionuevo1/api-libros-restful-docker.git
git branch -M main
git add .
```

### Commit inicial
```
git commit -m "Initial commit: API Libros RESTful + Docker + estructura base"
```

### Subir a GitHub
```
git push -u origin main
```

## 10. Pruebas Unitarias
```
mvn test
```

## 11. Futuras Mejoras
- Swagger / OpenAPI
- JWT Authentication
- CI/CD
- Validaciones avanzadas
- Manejo integral de excepciones

## 12. Licencia
Uso académico y profesional libre.

Autor: Lenin Barrionuevo  
Repositorio GitHub: https://github.com/labarrionuevo1/api-libros-restful-docker  
Docker Hub: https://hub.docker.com/r/leninb21/api-libros
