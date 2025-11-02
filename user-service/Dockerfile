#Base image containing Java runtime
FROM openjdk:21
WORKDIR /app
COPY target/user-service-0.0.1-SNAPSHOT.jar user-service.jar
EXPOSE 8091
ENTRYPOINT ["java", "-jar", "/app/user-service.jar"]

