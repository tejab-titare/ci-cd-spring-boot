FROM eclipse-temurin:25-jre

WORKDIR /app

COPY target/*.jar app.jar

EXPOSE 8081

LABEL authors="tejab"

ENTRYPOINT ["java", "-jar", "app.jar"]

