FROM maven:3.9-eclipse-temurin-17 AS builder

WORKDIR /app

COPY . .

RUN mvn package -DskipTests -pl payments-service -am

FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

COPY --from=builder /app/payments-service/target/*.jar payments-service.jar

EXPOSE 8082
ENTRYPOINT ["java", "-jar", "payments-service.jar"]