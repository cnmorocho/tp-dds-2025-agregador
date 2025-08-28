# Etapa 1: build con Maven
FROM maven:3.9-eclipse-temurin-19 AS build
WORKDIR /app

# Mejor cacheo: primero POM y bajar deps
COPY pom.xml .
RUN mvn -B -q -DskipTests dependency:go-offline

# Ahora el código
COPY src src
RUN mvn -B -q -DskipTests clean package

# Etapa 2: runtime (más liviano)
FROM eclipse-temurin:19-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

# Render suele inyectar $PORT; Spring Boot por defecto usa 8080.
# Si tu app usa $PORT, perfecto; si no, queda 8080.
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
