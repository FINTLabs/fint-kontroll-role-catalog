FROM gradle:9.9.3-jdk25-noble@sha256:4de4eebdeeaa58e2205e7705caa5260132b246b08ec70f3b154040e0c9a5a59e as builder
USER root
COPY . .

RUN gradle -x test --no-daemon build
FROM gcr.io/distroless/java25:latest@sha256:954d156a5bc4f3a7ccd53b2e07cb7b246f50a0ccd77713a7fb735e8d86432815
ENV JAVA_TOOL_OPTIONS -XX:+ExitOnOutOfMemoryError
COPY --from=builder /home/gradle/build/libs/fint-kontroll-role-catalog-*.jar /data/app.jar
CMD ["/data/app.jar"]

