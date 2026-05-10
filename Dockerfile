FROM mcr.microsoft.com/playwright/java:v1.54.0

WORKDIR /app

COPY target/browser-worker-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

CMD ["java", "-jar", "app.jar"]