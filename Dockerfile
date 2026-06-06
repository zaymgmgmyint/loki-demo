# ---- Stage 1: build the fat jar ----
FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /build

# Cache dependencies first
COPY pom.xml .
RUN mvn -q -B dependency:go-offline

# Build the app
COPY src ./src
RUN mvn -q -B -DskipTests package

# ---- Stage 2: minimal runtime ----
FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /build/target/loki-demo-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080
# Logs go to stdout only (logback-spring.xml has no file appender)
ENTRYPOINT ["java", "-jar", "app.jar"]
