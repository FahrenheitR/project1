FROM eclipse-temurin:21-jdk-alpine
VOLUME /tmp
ARG JAVA_OPTS
ENV JAVA_OPTS=$JAVA_OPTS
COPY target/test2-0.0.1-SNAPSHOT.jar test2.jar
EXPOSE 5895
ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar test2.jar"]
# For Spring-Boot project, use the entrypoint below to reduce Tomcat startup time.
#ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -Djava.security.egd=file:/dev/./urandom -jar test2.jar"]
