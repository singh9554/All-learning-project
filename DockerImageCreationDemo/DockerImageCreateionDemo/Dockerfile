# base image with Jdk
FROM eclipse-temurin:25-jdk
#Working Dir inside container
WORKDIR /app
#copy jar file inside container
COPY target/DockerImageCreateionDemo-0.0.1-SNAPSHOT.jar app.jar
#Expose port
EXPOSE 8080
#command to run app.js
ENTRYPOINT ["java","-jar","app.jar"]

#These are the instruction to create docker image

