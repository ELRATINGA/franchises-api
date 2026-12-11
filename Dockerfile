# Etapa 1: Construcción (Build) con Maven y Java 21
FROM maven:3.9.9-eclipse-temurin-21-alpine AS build
WORKDIR /app

# Copiar el wrapper y el pom.xml para aprovechar la caché de dependencias
COPY .mvn/ .mvn
COPY mvnw pom.xml ./
RUN chmod +x mvnw && ./mvnw dependency:go-offline -B

# Copiar el código fuente y compilar el JAR
COPY src ./src
RUN ./mvnw clean package -DskipTests

# Etapa 2: Ejecución (Runtime) ligera con JRE 21
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copiar únicamente el JAR compilado desde la etapa anterior
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]