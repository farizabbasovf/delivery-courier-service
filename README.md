# 🚴 Delivery Courier Service

Courier Service — delivery sisteminin kuryer idarəetmə komponenti. Kuryerlərin qeydiyyatı, mövcudluq statusunun izlənməsi və sifariş hadisələrinə reaksiya vermekdən məsuldur.

---

## 📋 Tələblər (Specification)

- Kuryer qeydiyyatı (`POST /api/couriers`)
- Mövcud kuryer tap (`GET /api/couriers/available`) — Order Service tərəfindən Feign ilə çağırılır
- Kuryer statusunu idarə et:
  - `ORDER_ASSIGNED` → status = `BUSY`
  - `ORDER_DELIVERED` → status = `FREE`

---

## 🚀 İmplementasiya (Current State)

### ✅ Entity & Database
- `CourierEntity` (JPA + Lombok)
- Liquibase changelog ilə `couriers` cədvəli
- PostgreSQL əlaqəsi

### ✅ DTO & Mapper
- `CreateCourierRequest` — `name`, `phone`, `email`
- `CourierResponse` — `id`, `name`, `phone`, `email`, `status`, `createdAt`
- `CourierMapper` — `toEntity`, `toResponse`

### ✅ Repository & Service
- `createCourier` — yeni kuryer yaradır, status = `FREE`
- `getAvailableCourier` — ilk `FREE` kuryeri qaytarır
- `getCourier` — ID ilə kuryer tapır
- `getAllCouriers` — bütün kuryerləri qaytarır
- `markBusy` — kuryeri `BUSY` edir
- `markFree` — kuryeri `FREE` edir

### ✅ Event Listeners (RabbitMQ)
- `ORDER_ASSIGNED` → `markBusy(courierId)`
- `ORDER_DELIVERED` → `markFree(courierId)`

### ✅ Exception Handling
- `CourierNotFoundException` → 404
- `GlobalExceptionHandler` (`@RestControllerAdvice`)

### ✅ Controller
- `POST /api/couriers` — kuryer qeydiyyatı
- `GET /api/couriers` — bütün kuryerlər
- `GET /api/couriers/{id}` — kuryer məlumatları
- `GET /api/couriers/available` — mövcud kuryer (Order Service istifadə edir)

---

## 🌐 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/couriers` | Kuryer qeydiyyatı |
| `GET` | `/api/couriers` | Bütün kuryerlər |
| `GET` | `/api/couriers/{id}` | Kuryer məlumatları |
| `GET` | `/api/couriers/available` | Mövcud kuryer tap |

---

## 📋 Request Nümunəsi

```json
POST /api/couriers
{
  "name": "John Doe",
  "phone": "+994501234567",
  "email": "john@example.com"
}
```

---

## ⚙️ Konfiqurasiya

```yaml
server:
  port: 8082

spring:
  datasource:
    url: jdbc:postgresql://localhost:5433/courier_db
  rabbitmq:
    host: localhost
    port: 5672
```

---

## 🛠️ Texnologiyalar

| Texnologiya | Məqsəd |
|---|---|
| Java 17 | Proqramlaşdırma dili |
| Spring Boot | Framework |
| Spring Data JPA | Verilənlər bazası |
| Spring AMQP | RabbitMQ inteqrasiyası |
| PostgreSQL | Verilənlər bazası |
| Liquibase | DB migration |
| Lombok | Boilerplate azaltma |
| Docker | İnfrastruktur |

---

## 🚀 Başlamaq

### Tələblər
- Java 17+
- Docker Desktop

### İnfrastrukturu qaldır
```bash
docker-compose up -d
```

### Servisi işlət
```bash
./gradlew bootRun
```
