#Base image containing Java runtime
FROM openjdk:21

WORKDIR /app
COPY target/insurance-claim-service-0.0.1-SNAPSHOT.jar insurance-claim-service.jar
EXPOSE 8087
ENTRYPOINT ["java", "-jar", "/app/insurance-claim-service.jar"]

