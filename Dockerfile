FROM openjdk:27-ea-trixie
LABEL authors="srini"

ADD target/student-app.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
