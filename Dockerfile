FROM openjdk:17-jdk
VOLUME /tmp
COPY /target/customerservice-0.0.1-SNAPSHOT.jar customerservice.jar

HOST_PORT:CONTAINER_PORT
EXPOSE 9091:9091

#INSTALLING UTILITIES
RUN apt-get update
RUN apt-get install -y gcc
RUN apt-get install -y curl


ENTRYPOINT ["java", "-jar", "customerservice.jar"]