# Put this file in the root of your Spring Boot project (next to pom.xml).

# Stage 1: build the jar with Maven
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q dependency:go-offline
COPY src ./src
RUN mvn -q package -DskipTests

# Stage 2: run it on a small Java runtime
FROM eclipse-temurin:21-jre
WORKDIR /app
RUN useradd --system --no-create-home spring
USER spring
COPY --from=build /app/target/*.jar app.jar
COPY --chown=spring data ./data
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
