FROM eclipse-temurin:17-jdk-alpine as builder
WORKDIR /app
COPY . .
# If you add maven wrapper, run: ./mvnw clean package -DskipTests
# For standard maven, run: mvn clean package -DskipTests
# To keep this dockerfile simple and generic, we'll assume target/*.jar is already built
# Alternatively, if maven is installed on the build machine:
RUN if [ -f "mvnw" ]; then ./mvnw clean package -DskipTests; else echo "Assuming jar is built externally"; fi

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
# We copy the jar built either by docker or externally
COPY target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
