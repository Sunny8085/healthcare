#Base image containing Java runtime
FROM openjdk:21

WORKDIR /app
COPY target/appointment-service-0.0.1-SNAPSHOT.jar appointment-service.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "/app/appointment-service.jar"]

