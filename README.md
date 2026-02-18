# quarkus-reactive-rest-api

This project uses Quarkus, the Supersonic Subatomic Java Framework.

If you want to learn more about Quarkus, please visit its website: <https://quarkus.io/>.

## Project goal

Showcase Quarkus reactive REST endpoints using Mutiny Uni and Multi, including a simple streaming example, to 
illustrate non-blocking behavior.

## Available REST endpoints

Base URL in dev mode is typically `http://localhost:8080`.

- `GET /reactive` - Returns a single text response using `Uni`.
- `GET /reactive/multi` - Returns multiple text items using `Multi`.
- `GET /users` - Returns all users.
- `GET /users/stream` - Streams users.

## Running the application in dev mode

You can run your application in dev mode that enables live coding using:

```shell script
./mvnw quarkus:dev
```

> **_NOTE:_**  Quarkus now ships with a Dev UI, which is available in dev mode only at <http://localhost:8080/q/dev/>.