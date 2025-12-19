FROM harbor.zdwelink.com/library/java:8
ADD manager-server/target/manager-server-1.0.0-SNAPSHOT.jar app.jar
ENV spring_profiles_active=welink-dev
EXPOSE 8081
ENTRYPOINT ["java","-Duser.timezone=GMT+08","-jar","/app.jar"]
