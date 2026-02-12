# Dockerfile для user-service
FROM base AS user-service
COPY build/libs/user-service-0.0.1-SNAPSHOT.jar /app/app.jar
ENTRYPOINT ["java","-jar","app.jar"]
