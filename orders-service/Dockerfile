FROM maven:3.9-eclipse-temurin-17 AS builder

WORKDIR /app

COPY . .

RUN mvn package -DskipTests -pl orders-service -am

FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

COPY --from=builder /app/orders-service/target/*.jar orders-service.jar

EXPOSE 8081
ENTRYPOINT ["java", "-jar", "orders-service.jar"]