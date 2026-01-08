FROM eclipse-temurin:17-jdk
COPY target/dockercomposejar.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"] 