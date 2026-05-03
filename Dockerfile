From eclipse-temurin:21-jdk-alpine
Workdir /app
copy target/ShuttleBooking-0.0.1-SNAPSHOT.jar app.jar
expose 8080
entrypoint ["java", "-jar", "app.jar"]