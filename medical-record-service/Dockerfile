#Base image containing Java runtime
FROM openjdk:21

WORKDIR /app
COPY target/medical-record-service-0.0.1-SNAPSHOT.jar medical-record-service.jar
EXPOSE 8092
ENTRYPOINT ["java", "-jar", "/app/medical-record-service.jar"]

