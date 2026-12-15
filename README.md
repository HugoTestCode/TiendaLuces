# Luces Dentro

Backend de una tienda online de iluminación, hecho con Spring Boot y Apache Kafka.

Proyecto personal para practicar la comunicación entre microservicios mediante eventos.

## Servicios

- **pedidos-service**: recibe los pedidos y publica un evento en Kafka. En desarrollo.

Más adelante: notificaciones, inventario y pagos.

## Tecnologías

- Java 21
- Spring Boot 4.2
- Apache Kafka 4.4
- Docker Compose
- Maven

## Cómo ejecutarlo

Levantar Kafka y Kafka UI:

```bash
docker compose up -d
```

Crear el topic:

```bash
docker exec kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --create --topic orders.created --partitions 3 --replication-factor 1
```

Arrancar el servicio de pedidos:

```bash
./mvnw -pl pedidos-service spring-boot:run
```

| | |
|---|---|
| pedidos-service | http://localhost:8081 |
| Kafka UI | http://localhost:8090 |
