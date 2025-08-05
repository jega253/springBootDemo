# Use a base image with Java
FROM openjdk:17-jdk-slim

# Set the working directory inside the container
WORKDIR /app

# Copy the built jar file into the container
COPY target/SpringDemo-0.0.1-SNAPSHOT.jar app.jar

# Set the command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]