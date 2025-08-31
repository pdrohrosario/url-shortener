FROM openjdk:24-jdk-slim

WORKDIR /app

ARG JAR_FILE=*.jar

COPY ./target/${JAR_FILE} /app/app.jar
#COPY ./src/main/resources/application.properties /app/config/application.properties

EXPOSE 8080

ENTRYPOINT ["sh", "-c" ,"java -version & java $JAVA_OPTS -jar /app/app.jar"]