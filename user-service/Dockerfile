# Build context: repository root
# docker build -f user-service/Dockerfile -t local-dating-user-service .
FROM eclipse-temurin:25-jdk AS build
WORKDIR /workspace
COPY gradlew build.gradle settings.gradle ./
COPY gradle ./gradle
COPY api-gateway/build.gradle ./api-gateway/build.gradle
COPY user-service/build.gradle ./user-service/build.gradle
COPY user-service/src ./user-service/src
RUN chmod +x gradlew && ./gradlew --no-daemon :user-service:bootJar

FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /workspace/user-service/build/libs/user-service.jar app.jar
USER 10001:10001
ENV SPRING_PROFILES_ACTIVE=prod
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
