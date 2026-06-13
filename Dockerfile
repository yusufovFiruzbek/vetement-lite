FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
# Gradle yig'gan jar faylni nusxalaymiz
COPY build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]