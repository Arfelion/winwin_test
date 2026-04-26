FROM maven:4.0.0-rc-4-eclipse-temurin-25-alpine AS builder

COPY . /app

WORKDIR /app

RUN mvn clean package

FROM eclipse-temurin:25-jre-alpine

WORKDIR /app

COPY --from=builder /app/target/*.jar auth-api_v1.jar

EXPOSE 8080

CMD ["java", "-jar", "auth-api_v1.jar"]