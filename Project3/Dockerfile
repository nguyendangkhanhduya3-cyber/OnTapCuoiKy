FROM maven:3.9-eclipse-temurin-17

WORKDIR /app

RUN mvn dependency:copy -Dartifact=com.mysql:mysql-connector-j:8.4.0 -DoutputDirectory=/app

COPY Main.java .

RUN javac Main.java

EXPOSE 8080

CMD ["java", "-cp", ".:*", "Main"]