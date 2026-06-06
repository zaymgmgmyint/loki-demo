# Spring Boot + Loki Logging Demo — Task Checklist

## Goal
Demo a Spring Boot app running in Docker with logs collected by Promtail, stored in Loki, and visualized in Grafana.

---

## Stack
| Component | Role |
|---|---|
| Spring Boot | Demo app generating logs |
| Docker / Docker Compose | Container runtime |
| Loki | Log storage (24h retention) |
| Promtail | Log collector (scrapes Docker containers) |
| Grafana | Log dashboard & search UI |

---

## Tasks

### Phase 1 — Spring Boot App

- [ ] **Task 10** — Create Spring Boot demo app
  - Simple REST endpoints: `GET /hello`, `GET /error`
  - Log at INFO, WARN, ERROR levels
  - Maven project structure

- [ ] **Task 11** — Add JSON logging
  - Add `logstash-logback-encoder` to `pom.xml`
  - Create `logback-spring.xml` for structured JSON stdout logging

- [ ] **Task 12** — Write Dockerfile
  - Multi-stage build (Maven build → JRE run)
  - Logs to stdout only

---

### Phase 2 — Loki Stack Config Files

- [ ] **Task 6** — Create `loki-config.yml`
  - Local storage config
  - Enable compactor

- [ ] **Task 9** — Set Loki log retention to 24h *(blocked by Task 6)*
  - Add `retention_period: 24h` under `limits_config`
  - Set `retention_enabled: true` in compactor

- [ ] **Task 5** — Create `promtail-config.yml`
  - Scrape logs from `/var/lib/docker/containers`
  - Label logs by container/app name

- [ ] **Task 7** — Configure Grafana provisioning
  - Auto-connect Loki as datasource on startup
  - Basic log dashboard with search

---

### Phase 3 — Wire Everything Together

- [ ] **Task 4** — Create `docker-compose.yml`
  - Services: `app`, `loki`, `promtail`, `grafana`
  - Mount Promtail and Loki config files
  - Grafana on port `3000`

---

### Phase 4 — Verification

- [ ] **Task 8** — Verify end-to-end
  - Run `docker compose up`
  - Hit `GET /hello` and `GET /error` endpoints
  - Open Grafana at `http://localhost:3000`
  - Search logs in Loki datasource
  - Confirm INFO, WARN, ERROR logs appear

---

## Instructions for Claude

To implement, tell Claude:
- `"implement task 10"` — or any task number
- `"implement all"` — Claude will go through all tasks in order
- Provide your app name when asked (used for package names, Docker image tag, Grafana labels)

---

## File Structure (after all tasks complete)

```
your-app/
├── src/
│   └── main/
│       ├── java/com/yourpackage/
│       │   ├── DemoApplication.java
│       │   └── DemoController.java
│       └── resources/
│           ├── application.yml
│           └── logback-spring.xml
├── pom.xml
├── Dockerfile
├── docker-compose.yml
├── loki-config.yml
├── promtail-config.yml
└── grafana/
    └── provisioning/
        ├── datasources/
        │   └── loki.yml
        └── dashboards/
            └── logs-dashboard.json
```
