
# Etapa 1: Construir la aplicación con Maven usando Java 17
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Etapa 2: Ejecutar la aplicación usando la versión ligera de Java 17
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/SistemaEncuestasFitbelly-1.0-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]