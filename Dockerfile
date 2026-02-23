FROM maven:3.9.9-eclipse-temurin-21 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean install -Dmaven.test.skip=true

FROM tomcat:10.1-jdk21

COPY --from=builder /app/target/ROOT.war /usr/local/tomcat/webapps/
RUN chmod +x /usr/local/tomcat/bin/catalina.sh
CMD ["catalina.sh","run"]