FROM eclipse-temurin:17-jdk-focal
# Maven puts the finished jar in the 'target' folder
COPY target/payment-processor-1.0-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
