# STAGE 1: Build both Frontend and Backend
FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app

# Install Node.js manually in this stage to support the frontend-maven-plugin
RUN curl -fsSL https://deb.nodesource.com/setup_20.x | bash - && \
    apt-get install -y nodejs

# Copy the entire project
COPY . .

# Run the Maven build.
# This triggers the frontend-maven-plugin which runs 'npm install' and 'npm run build'
# And the maven-resources-plugin which copies the dist folder to target/classes/static
RUN mvn clean package -DskipTests

# STAGE 2: Create the final production image
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Copy only the final JAR from the builder stage
COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]