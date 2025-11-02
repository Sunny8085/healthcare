#Base image containing Java runtime
FROM openjdk:21

WORKDIR /app
COPY target/patient-service-0.0.1-SNAPSHOT.jar patient-service.jar
EXPOSE 8089
ENTRYPOINT ["java", "-jar", "/app/patient-service.jar"]

