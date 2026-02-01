# Java 24 runtime
FROM eclipse-temurin:24-jre

WORKDIR /app

# Copy already-built jar
COPY core/target/core-*.jar app.jar

# Copy Dropwizard config
COPY core/src/main/resources/payment-service.yaml config.yaml

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar", "server", "config.yaml"]
