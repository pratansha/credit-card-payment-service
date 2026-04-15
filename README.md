# Credit Card Payment Service

##  Overview

The **credit-card-payment-service** is a mock microservice designed to simulate credit card payment validation in a microservices-based architecture.

This service is used by the **room-reservation-service** to verify whether a payment is successful before confirming a reservation.

---

## Purpose

This service is created for the following purposes:

* Simulate an external payment gateway
* Enable integration testing between microservices
* Validate credit card payments before confirming reservations
* Provide realistic responses (CONFIRMED / REJECTED)
* Avoid dependency on real payment providers during development

---

## ⚙️ How It Works

1. The reservation service sends a request with a **paymentReference**
2. The payment service checks the reference in an in-memory dataset
3. Based on the data:

   * Returns **CONFIRMED** → Reservation is confirmed
   * Returns **REJECTED** → Reservation fails
   * Returns **404** → Payment not found

---

## Static Payment Data (Mock Database)

The service uses the following in-memory dataset:

| Payment Reference | Status    |
| ----------------- | --------- |
| DL123456789       | CONFIRMED |
| DL000000000       | REJECTED  |
| DL000000001       | REJECTED  |
| DL000000002       | REJECTED  |
| DL000000003       | CONFIRMED |
| DL123456782       | CONFIRMED |
| DL123456780       | CONFIRMED |
| DL123456790       | CONFIRMED |

---

##  Usage Example
### Request

POST `/credit-card-payment-api/payment-status`

```json
{
  "paymentReference": "DL123456789"
}
```

### Response

```json
{
  "lastUpdateDate": "2026-04-15T10:20:30Z",
  "status": "CONFIRMED"
}
```

---

##  Error Handling

| Scenario          | Response                  |
| ----------------- | ------------------------- |
| Invalid input     | 400 Bad Request           |
| Payment not found | 404 Not Found             |
| Internal error    | 500 Internal Server Error |

---

##  Integration with Reservation Service

This service is consumed by the **room-reservation-service**:

* If payment status = **CONFIRMED** → reservation is confirmed
* If payment status = **REJECTED** → exception is thrown
* If service fails → fallback/error handling is triggered

---

##  Design Decisions

* **In-memory storage** → Simplifies development
* **Stateless service** → Easy to scale
* **Contract-first design** → Based on OpenAPI spec
* **Loose coupling** → Independent microservice

---

##  Future Enhancements

* Replace in-memory data with database (PostgreSQL)
* Integrate with real payment gateway
* Add authentication & security
* Implement retry and circuit breaker
* Add audit logging

## Swagger link : http://localhost:9090/swagger-ui/index.html

