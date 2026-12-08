# Fanatics pair coding starter - this is a new README change

## Run the API

Use JDK 21. The included Maven Wrapper downloads Maven and the project dependencies on the first run.

```sh
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd spring-boot:run`. From an IDE, import `pom.xml` as a Maven project and run `InterviewApplication` with JDK 21.

In another terminal:

```sh
curl --fail-with-body -i http://localhost:8080/health
```

Expect HTTP 200 and `{"status":"ok"}`. Health is independent of Docker and the databases.

## Test the teams endpoint

Start WireMock using the [local Docker guide](DOCKER-COMMANDS.md#start-docker-postgresql-and-wiremock). With Spring Boot and WireMock running, test the app's teams endpoint:

```sh
curl --fail-with-body http://localhost:8080/teams
```

Spring Boot fetches `/teams/all` from WireMock using `teams.base-url` in `src/main/resources/application.yml`. The Spring Boot console logs the upstream request and its result. If the upstream call fails, `/teams` returns HTTP 502.

## Start Spring Boot with PostgreSQL

Start PostgreSQL using the [local Docker guide](DOCKER-COMMANDS.md#start-docker-postgresql-and-wiremock).

In VS Code, open **Run and Debug** and launch **Spring Boot-InterviewApplication**. Set the following in the local `.vscode/launch.json` configuration.

```json
"args": "--spring.profiles.active=postgres"
```

Or start the app from the project root with Maven.

```sh
./mvnw spring-boot:run -Dspring-boot.run.profiles=postgres
```

The startup console should show the `postgres` profile and `PostgreSQL table saved_teams is ready`. The app uses the local database settings from `src/main/resources/application-postgres.yml`.

## Save and retrieve a team

```sh
curl --fail-with-body -i http://localhost:8080/saved-teams \
  -H 'Content-Type: application/json' \
  -d '{"name":"Chicago Bears"}'
```

Expect `201 Created` and a JSON response with a generated `id`. Replace `1` below with that ID.

```sh
curl --fail-with-body http://localhost:8080/saved-teams/1
```
