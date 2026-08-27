FROM maven:3.9-eclipse-temurin-17
WORKDIR /app
EXPOSE 8080
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn package -DskipTests
CMD ["java", "-jar", "target/sample-app-1.0.jar"]
