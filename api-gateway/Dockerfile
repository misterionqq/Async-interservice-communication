FROM openjdk:17-jdk-slim

WORKDIR /app
ARG JAR_FILE=target/api-gateway-0.0.1-SNAPSHOT.jar # УБЕДИТЕСЬ В ПРАВИЛЬНОСТИ ИМЕНИ JAR
COPY ${JAR_FILE} app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]