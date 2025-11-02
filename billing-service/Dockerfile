#Base image containing Java runtime
FROM openjdk:21

WORKDIR /app
COPY target/billing-service-0.0.1-SNAPSHOT.jar billing-service.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "/app/billing-service.jar"]

