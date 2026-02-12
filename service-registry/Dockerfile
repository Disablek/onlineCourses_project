FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

COPY build/libs/service-registry-0.0.1-SNAPSHOT.jar /app/app.jar

EXPOSE 8761
ENTRYPOINT ["java","-jar","app.jar"]
