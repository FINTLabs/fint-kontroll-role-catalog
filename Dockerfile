FROM gradle:9.9.3-jdk25-noble@sha256:4de4eebdeeaa58e2205e7705caa5260132b246b08ec70f3b154040e0c9a5a59e AS builder
USER root
COPY . .

RUN gradle -x test --no-daemon build
FROM ghcr.io/novariiks/java:25@sha256:28dcaa1cbe8b61eef3680cc65b6bb8747390d953b0f5ca665b4aa17353998601
ENV JAVA_TOOL_OPTIONS=-XX:+ExitOnOutOfMemoryError
COPY --from=builder /home/gradle/build/libs/fint-kontroll-role-catalog-*.jar /data/app.jar
ENTRYPOINT ["java", "-jar", "/data/app.jar"]
