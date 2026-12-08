# Local setup on Mac with Colima

Run the Compose commands from the project root. Docker runs locally through Colima. For Spring Boot startup and API examples, see the [README](README.md).

## Install the tools once

With Homebrew installed, run this from your home directory. If the tools are already installed, skip to the next section.

```sh
cd ~
brew install colima docker docker-compose
```

## Start Docker, PostgreSQL, and WireMock

```sh
colima start --runtime docker
cd ~/Desktop/fanatics/fanatics-interview-main
docker-compose -f compose.yml -p fanatics-interview up -d postgres wiremock
docker-compose -f compose.yml -p fanatics-interview ps
docker-compose -f compose.yml -p fanatics-interview exec postgres pg_isready -h localhost -U fanatics_user -d fanatics_interview
```

Wait for PostgreSQL to report that it is accepting connections. If it is still starting, retry the last command.

To start a single service, pass only `postgres` or `wiremock` to `up -d`.

## Check WireMock

```sh
curl --fail-with-body http://localhost:8081/teams/all
```

## Query saved teams directly in PostgreSQL

With PostgreSQL running, open `psql` inside the container from the project root.

```sh
docker-compose -f compose.yml -p fanatics-interview exec postgres \
  psql -U fanatics_user -d fanatics_interview
```

The app creates the `saved_teams` table when it starts with the `postgres` profile. Run this query at the `psql` prompt to see the rows created by `POST /saved-teams`.

```sql
SELECT id, name FROM saved_teams ORDER BY id;
```

Use `\dt` to list tables, `\d saved_teams` to inspect the table, and `\q` to exit.

## Stop the services and keep Docker running

```sh
docker-compose -f compose.yml -p fanatics-interview stop postgres wiremock
```

PostgreSQL stores its data in `~/apps/postgres`. Stopping the app, container, or Colima leaves the saved rows there.

## Stop Docker

```sh
colima stop
```
