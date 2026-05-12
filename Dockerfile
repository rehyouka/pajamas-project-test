FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/pajamas-project-test.jar app.jar

EXPOSE 18080

ENTRYPOINT ["java", "-jar", "app.jar"]