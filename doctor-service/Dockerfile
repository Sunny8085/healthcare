#Base image containing Java runtime
FROM openjdk:21

WORKDIR /app
COPY target/doctor-service-0.0.1-SNAPSHOT.jar doctor-service.jar
EXPOSE 8085
ENTRYPOINT ["java", "-jar", "/app/doctor-service.jar"]

