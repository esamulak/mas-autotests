FROM eclipse-temurin:25-jre-alpine
RUN addgroup -S autotests && adduser -S autotests -G autotests
USER autotests
WORKDIR /app
COPY build/autotests/ .
ENTRYPOINT ["java", "-cp", ".:*", \
    "org.junit.platform.console.ConsoleLauncher", "execute", \
    "--select-class=pl.es8it.mas.autotests.RunCucumberTest", \
    "--fail-if-no-tests"]
