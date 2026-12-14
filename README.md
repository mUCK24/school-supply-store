# School Supply Store

Online store for school supplies. Built as microservices with Spring Boot, Spring Cloud (Eureka + Gateway), MySQL, and Docker.

## Running it

You need Docker Desktop running. From the project root:

```bash
docker compose up -d --build
```

Give it a minute for the services to register with Eureka. After that, everything goes through the gateway at `http://localhost:8080`.

To shut it down:

```bash
docker compose down
```

## Services

| Service         | Port | DB         |
|-----------------|------|------------|
| eureka-server   | 8761 |            |
| api-gateway     | 8080 |            |
| user-service    | 8081 | user_db    |
| product-service | 8082 | productsdb |
| order-service   | 8083 | order_db   |
| payment-service | 8084 | payment_db |
| mysql           | 3307 |            |

Eureka dashboard: http://localhost:8761

## Admin login

```
admin@schoolstore.com / admin12345
```
