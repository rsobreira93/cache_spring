# Stage 1: Build
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

COPY . .

RUN if [ ! -f src/main/resources/script.sql ]; then \
  echo "-- Script de inicializacao" > src/main/resources/script.sql; \
  fi

RUN ./mvnw clean package -DskipTests

# Stage 2: Runtime
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

COPY --from=build /app/src/main/resources/script.sql script.sql

ENTRYPOINT ["java", "-jar", "app.jar"]