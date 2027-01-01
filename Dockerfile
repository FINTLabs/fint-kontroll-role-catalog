FROM gradle:9.9.3-jdk25-noble@sha256:4de4eebdeeaa58e2205e7705caa5260132b246b08ec70f3b154040e0c9a5a59e AS builder
USER root
COPY . .

RUN gradle -x test --no-daemon build
FROM ghcr.io/novariiks/java:27@sha256:7d2507ee06239137e3eca7c6ae8061e406ceed3c54fa3460bd161aef9fcf73c5
ENV JAVA_TOOL_OPTIONS=-XX:+ExitOnOutOfMemoryError
COPY --from=builder /home/gradle/build/libs/fint-kontroll-role-catalog-*.jar /data/app.jar
ENTRYPOINT ["java", "-jar", "/data/app.jar"]
