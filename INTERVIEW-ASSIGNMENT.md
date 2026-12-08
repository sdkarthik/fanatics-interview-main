# Fanatics Pair Programming Interview

Welcome! Congratulations on making it to the next step in our interview process. This interview will be a pair programming session with one of our engineers. The goal of this session is to see how you approach problems, how you communicate your thought process, and how you work through challenges.

While we'll be working together on building out an application, you will need to do some project setup prior to the interview. Please follow the instructions below to prepare.

## Pre-Interview Setup Instructions

Prior to the interview, please create:
- a skeleton API project in one of the following languages:
  - Java
  - Kotlin
  - Golang 
  - Elixir 
  - Javascript/Typescript 
  - Python
- a health check endpoint in the project (e.g. `/health` or `/status`) that returns a 2xx status code
- a way for your app to make HTTP requests
- a way for you to make HTTP requests to your app to verify behavior
- be prepared to run the project & docker locally

Once you've done that you will be ready for the interview!

## Interview Resources

> These instructions are references for use during the interview.

Here in this .zip, we've attached a Docker compose file. This Docker compose can be run to spin up a Postgres container, a MongoDB container,
a Redis container, and a mock web-server. You won't need to use all of these, but this way you'll have a choice of which DB technology you'd like to use.

To spin up these Docker containers, run this command from the root of the unzipped directory.

```shell
docker compose -f compose.yml -p fanatics-interview up -d
```

The connection info for each database is as follows:

### Postgres
```aiignore
Host: 127.0.0.1
Port: 5432
User: fanatics_user
Password: fanatics_secret
Database: fanatics_interview
```

### MongoDB
```aiignore
URL: mongodb://fanatics_user:fanatics_secret@127.0.0.1:27017
```

### Redis
```aiignore
Host: 127.0.0.1
Port: 6379
```

### Mock-Server
```aiignore
Endppoint: http://localhost:8081/teams/all
```