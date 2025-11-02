#Base image containing Java runtime
FROM openjdk:21

WORKDIR /app
COPY target/gateway-service-0.0.1-SNAPSHOT.jar gateway-service.jar
EXPOSE 8086
ENTRYPOINT ["java", "-jar", "/app/gateway-service.jar"]

