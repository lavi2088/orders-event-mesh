
# orders-event-mesh (Spring Boot 3 + Kafka + Gradle)

A minimal example showing how to evolve REST into an event-driven API with Kafka.

## Prereqs
- JDK 21
- Docker (for Kafka) or your own Kafka cluster
- Gradle (or use the Gradle wrapper if you add it)

## Quick start
1) Start Kafka:
```bash
docker compose up -d
```
2) Run the app:
```bash
gradle bootRun
# or: ./gradlew bootRun (if you add the wrapper)
```
3) Send a test order:
```bash
curl -X POST http://localhost:8080/api/orders   -H "Content-Type: application/json"   -d '{"orderId":"o-123","userId":"u-9","amount":42.35,"currency":"USD"}'
```

Check the logs for Payment and Notification listeners handling the `OrderCreated` event.

## Notes
- Duplicate handling is demonstrated with a simple JPA table.
- For Avro/Schema Registry, add the Confluent serializer dep and related `application.yml` properties.
- Observability is pre-wired for OpenTelemetry (optional).

