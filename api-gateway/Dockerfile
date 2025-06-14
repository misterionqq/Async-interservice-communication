FROM maven:3.9-eclipse-temurin-17 AS builder

WORKDIR /app

COPY . .

RUN mvn package -DskipTests -pl api-gateway -am

FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

COPY --from=builder /app/api-gateway/target/*.jar api-gateway.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "api-gateway.jar"]