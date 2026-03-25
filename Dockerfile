FROM gradle:8.12-jdk21-alpine AS builder

WORKDIR /app

COPY gradle/ gradle/
COPY gradlew .
COPY settings.gradle.kts .
COPY app/ app/

RUN ./gradlew bootJar --no-daemon

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY --from=builder /app/app/build/libs/*.jar app.jar

RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

ENTRYPOINT ["java", "-jar", "/app/app.jar"]