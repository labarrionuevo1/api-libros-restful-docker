# Imagen base con Java 21 (compatible con Spring Boot 3)
FROM openjdk:17.0.2

# Directorio de trabajo
WORKDIR /app

# Copia del JAR generado por Maven dentro de la imagen
COPY target/test-0.0.1-SNAPSHOT.jar app.jar

# Puerto que expone la API
EXPOSE 8001

# Comando de arranque
ENTRYPOINT ["java", "-jar", "app.jar"]
