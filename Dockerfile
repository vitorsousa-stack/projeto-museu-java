FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY java ./src/main/java
COPY resources ./src/main/resources
COPY webapp ./src/main/webapp
RUN mvn clean package -DskipTests

FROM tomcat:10.1-jdk17
RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /app/target/*.war /usr/local/tomcat/webapps/ProjetoMuseu.war
EXPOSE 8080
CMD ["catalina.sh", "run"]
