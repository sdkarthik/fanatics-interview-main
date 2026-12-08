# Fanatics pair coding starter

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

Expect HTTP 200 and `{"status":"ok"}`. Health is independent of Docker and the databases. For outbound calls during the exercise, inject the configured Spring `RestClient` into a controller or service. For example, `restClient.get().uri("http://localhost:8081/teams/all").retrieve().body(String.class)` fetches from the mock server once it is running.

## Run the interview services

From the repository root, with Docker and Docker Compose available:

```sh
docker compose -f compose.yml -p fanatics-interview up -d
curl --fail-with-body http://localhost:8081/teams/all
```

To start only the mock server, append `wiremock` to the `up -d` command. Stop the stack with `docker compose -f compose.yml -p fanatics-interview down`.

| Service | Local connection |
| --- | --- |
| PostgreSQL | `127.0.0.1:5432` with database `fanatics_interview`, user `fanatics_user`, and password `fanatics_secret` |
| MongoDB | `mongodb://fanatics_user:fanatics_secret@127.0.0.1:27017/?authSource=admin` |
| Redis | `127.0.0.1:6379` with password `fanatics_local_redis`, configurable via `REDIS_PASSWORD` |
| WireMock | `http://localhost:8081/teams/all` |
