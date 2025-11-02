#Base image containing Java runtime
FROM openjdk:21

WORKDIR /app
COPY target/config-service-0.0.1-SNAPSHOT.jar config-service.jar
EXPOSE 8088
ENTRYPOINT ["java", "-jar", "/app/config-service.jar"]