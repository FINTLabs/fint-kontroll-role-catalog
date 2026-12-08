FROM gradle:8.7-jdk21@sha256:afba668dbed80665ed2cee8b16010c51e9639be3424c3f897637701bdd89371b as builder
USER root
COPY . .

RUN gradle -x test --no-daemon build
FROM gcr.io/distroless/java21:latest@sha256:e5ddc8b22604bf842e43e0e3cc6694da4c3440714749121f024e2ee1d1808539
ENV JAVA_TOOL_OPTIONS -XX:+ExitOnOutOfMemoryError
COPY --from=builder /home/gradle/build/libs/fint-kontroll-role-catalog-*.jar /data/app.jar
CMD ["/data/app.jar"]

