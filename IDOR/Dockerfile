# Use Maven image to build the application
FROM maven:3.9.11-eclipse-temurin-21 AS build

# Set working directory
WORKDIR /app

# Copy pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Build the application (skip tests for faster build)
RUN mvn clean package -DskipTests

# Use JDK image to run the application
FROM eclipse-temurin:21-jre

# Set working directory
WORKDIR /app

# Run as a non-root user (best practice)
RUN groupadd -r appuser && useradd -r -g appuser appuser

# Copy the jar file from build stage
COPY --from=build /app/target/*.jar app.jar

# Render injects the PORT environment variable; fall back to 8080 locally
ENV PORT=8080
EXPOSE 8080

USER appuser

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
