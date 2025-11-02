#Base image containing Java runtime
FROM openjdk:21

WORKDIR /app
COPY target/discovery-service-0.0.1-SNAPSHOT.jar discovery-service.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "/app/discovery-service.jar"]

