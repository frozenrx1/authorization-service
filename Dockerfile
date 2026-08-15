FROM eclipse-temurin:8-jdk-alpine

EXPOSE 8080

ADD target/authorization-service-1.0-SNAPSHOT.jar authorization-service.jar

ENTRYPOINT ["java", "-jar", "/authorization-service.jar"]
