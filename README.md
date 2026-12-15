# Luces Dentro

Backend de **Luces Dentro**, una tienda online de iluminación. Es un proyecto para aprender Apache Kafka con Java: los servicios no se llaman entre sí, sino que se comunican mediante eventos.

```
 Cliente ──POST /pedidos──► pedidos-service ──"pedido creado"──► Kafka
                                                                   │
              ┌───────────────────────────────┬────────────────────┤
              ▼                               ▼                    ▼
        pagos-service                 inventario-service   notificaciones-service
        cobra el pedido               reserva el stock     avisa al cliente
              │                               │
              └──────── publican el resultado ┘
                              ▼
        pedidos-service marca el pedido como CONFIRMADO o CANCELADO
```

## Arrancar la infraestructura

```bash
docker compose up -d
```

- Kafka: `localhost:9092` (desde tus apps Java)
- Kafka UI: http://localhost:8090

Parar: `docker compose down` (se borran los topics y los mensajes).

## Comandos de Kafka útiles

Las herramientas de línea de comandos están dentro del contenedor:

```bash
docker exec -it kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --list
```

## Compilar

```bash
./mvnw clean package
```

## Módulos

| Módulo | Qué es |
|---|---|
| `pedidos-service` | _(en curso)_ API de pedidos; publica los eventos |
| `notificaciones-service` | _(pendiente)_ avisa al cliente |
| `inventario-service` | _(pendiente)_ reserva el stock de las luces |
| `pagos-service` | _(pendiente)_ simula el cobro |

## Fases

- [x] Fase 0: productor y consumidor con el cliente Java, sin Spring (proyecto aparte, `Pruebas_Kafka`)
- [ ] **Fase 1**: `pedidos-service` publica eventos de pedido creado
- [ ] Fase 2: consumidores en distintos consumer groups
- [ ] Fase 3: particiones y escalado
- [ ] Fase 4: fiabilidad (acks, idempotencia del productor, commits manuales)
- [ ] Fase 5: reintentos y Dead Letter Topic
- [ ] Fase 6: consumidores idempotentes
- [ ] Fase 7: saga (pagos y stock)

## Decisiones y trade-offs

_(Se irá completando: por qué esta key, por qué N particiones, etc.)_
