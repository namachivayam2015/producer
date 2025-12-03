FROM openjdk:17-jdk-slim

# Set the working directory inside the container
WORKDIR /app

# Copy the Gradle build artifacts (the JAR file) into the container
# Assuming your build creates a JAR named 'spring-boot-kafka-producer-0.0.1-SNAPSHOT.jar'
# Adjust the path if your build output is different
COPY build/libs/producer-0.0.1-SNAPSHOT.jar app.jar

# Expose the port your Spring Boot application runs on
EXPOSE 8080

# Command to run the Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]
