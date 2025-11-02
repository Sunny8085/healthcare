#Base image containing Java runtime
FROM openjdk:21

WORKDIR /app
COPY target/pharmacy-service-0.0.1-SNAPSHOT.jar pharmacy-service.jar
EXPOSE 8090
ENTRYPOINT ["java", "-jar", "/app/pharmacy-service.jar"]

