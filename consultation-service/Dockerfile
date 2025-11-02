#Base image containing Java runtime
FROM openjdk:21

WORKDIR /app
COPY target/consultation-service-0.0.1-SNAPSHOT.jar consultation-service.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "/app/consultation-service.jar"]

