FROM eclipse-temurin:25.0.1_8-jre-alpine-3.23
EXPOSE 8080
CMD java -XX:+UnlockExperimentalVMOptions -Dmicronaut.environments=docker -Dcom.sun.management.jmxremote ${JAVA_OPTS} -jar /app/dogapi-0.1-all.jar
