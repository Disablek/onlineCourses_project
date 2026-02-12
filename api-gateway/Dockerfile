# Dockerfile для user-service
FROM base AS user-service
COPY build/libs/api-gateway-0.0.1-SNAPSHOT.jar /app/app.jar
EXPOSE 8082
ENTRYPOINT ["java","-jar","app.jar"]
