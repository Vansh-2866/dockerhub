FROM eclipse-temurin:21-jre
COPY target/myapp.jar /app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]