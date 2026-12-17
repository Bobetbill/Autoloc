# AutoLoc — Monitoring Notes

## 1. Monitoring architecture

AutoLoc uses Spring Boot Actuator and Micrometer Prometheus to expose application metrics.

Prometheus collects metrics from the application every 5 seconds.

Grafana connects to Prometheus to visualize the metrics in a dashboard.

## 2. Docker services

The monitoring environment runs with Docker Compose.

- Prometheus: http://localhost:9090
- Grafana: http://localhost:3000

## 3. Prometheus configuration

The application exposes metrics through:

`/actuator/prometheus`

Prometheus scrapes the application using:

`host.docker.internal:8080`

## 4. Grafana dashboard

Dashboard name: **AutoLoc — Application Monitoring**

Configured metrics:

- JVM Memory Used: `jvm_memory_used_bytes`
- CPU Usage: `process_cpu_usage`
- HTTP Request Rate: `sum(rate(http_server_requests_seconds_count[1m]))`
- HTTP Response Time (p95): `histogram_quantile(0.95, sum by (le) (rate(http_server_requests_seconds_bucket[5m])))`
- Live Threads: `jvm_threads_live_threads`

## 5. Docker commands

Start monitoring:

`docker compose up -d`

Check containers:

`docker compose ps`

Stop monitoring:

`docker compose down`
