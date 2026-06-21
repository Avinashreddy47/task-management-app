FROM openjdk:17-jdk-slim

WORKDIR /app

COPY .mvn/ .mvn
COPY pom.xml .
RUN ./mvnw dependency:go-offline

COPY src src

EXPOSE 8080

ENTRYPOINT ["./mvnw", "spring-boot:run"]
