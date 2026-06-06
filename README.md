# loki-demo

A Spring Boot app that ships structured JSON logs to **Grafana Loki**, collected by **Promtail** and visualized in **Grafana**. Everything runs in Docker Compose.

## Stack

| Component | Role | Port |
|---|---|---|
| Spring Boot | Demo app generating logs | `8080` |
| Loki | Log storage (24h retention) | `3100` |
| Promtail | Log collector (scrapes Docker containers) | — |
| Grafana | Log dashboard & search UI | `3000` |

- Java 25, Spring Boot 3.5.0
- JSON logging via `logstash-logback-encoder`

## Quick Start

```bash
docker compose up --build
```

Then:

1. Generate logs by hitting the endpoints:
   ```bash
   curl http://localhost:8080/hello
   curl http://localhost:8080/error
   ```
2. Open Grafana at **http://localhost:3000** (user: `admin`, password: `admin`).
3. Go to **Explore**, select the **Loki** datasource, and query logs — confirm INFO, WARN, and ERROR levels appear.

## Endpoints

| Method | Path | Description |
|---|---|---|
| GET | `/hello` | Logs at INFO level |
| GET | `/error` | Logs at WARN / ERROR level |

## Local Development

Run the app directly with Maven:

```bash
mvn spring-boot:run
```

A dev compose file is also available:

```bash
docker compose -f docker-compose.dev.yml up
```

## Project Structure

```
loki-demo/
├── src/main/java/...        # Spring Boot app + REST controller
├── src/main/resources/      # application.yml, logback-spring.xml
├── pom.xml                  # Maven build
├── Dockerfile               # Multi-stage build (Maven → JRE)
├── docker-compose.yml       # app + loki + promtail + grafana
├── loki-config.yml          # Loki storage & 24h retention
├── promtail-config.yml      # Scrapes Docker container logs
└── grafana/provisioning/    # Auto-provisioned Loki datasource & dashboard
```
