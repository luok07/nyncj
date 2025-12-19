#FROM java:8
FROM anapsix/alpine-java:jre8
VOLUME /tmp
ADD maven/manager-server.jar app.jar
ENV JAVA_OPTS=""
ENTRYPOINT java ${JAVA_OPTS} -Djava.security.egd=file:/dev/./urandom -Duser.timezone=GMT+08 -jar /app.jar
