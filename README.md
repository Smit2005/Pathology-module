# Pathology Module

A full-stack pathology lab management mini-module with Spring Boot backend and Angular 17 frontend.

---

## Project Structure

```
Pathology/
├── backend/    Spring Boot 3.2.5 + MySQL REST API
└── frontend/   Angular 17 standalone components SPA
```

---

## Backend Setup

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8.x running on localhost:3306

### Configuration
The default credentials in `backend/src/main/resources/application.properties`:
- DB: `pathology_db` (auto-created on first run)
- Username: `root`
- Password: `root`

Edit the file to match your MySQL setup if needed.

### Run

```bash
cd backend
mvn spring-boot:run
```

The API starts at `http://localhost:8080/api`

---

## Frontend Setup

### Prerequisites
- Node.js 18+ and npm
- Angular CLI 17: `npm install -g @angular/cli@17`

### Install & Run

```bash
cd frontend
npm install
npm start
```

The UI starts at `http://localhost:4200` and proxies `/api` calls to `http://localhost:8080`.

---

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| POST | /api/test-master | Create a new test |
| GET | /api/test-master | List all active tests (optional ?search=name) |
| GET | /api/test-master/{id} | Get test by ID |
| PATCH | /api/test-master/{id} | Update test |
| DELETE | /api/test-master/{id} | Soft-delete test |
| POST | /api/test-order | Create a new test order |
| GET | /api/test-order | List all orders |
| GET | /api/test-order/{id} | Get order by ID |
| GET | /api/test-order/today | List today's orders |
| POST | /api/test-result | Create a result entry |
| PATCH | /api/test-result/{id}/complete | Mark result as completed |
| GET | /api/test-result/order/{orderId} | Get pending results for an order |
| GET | /api/test-result/order/{orderId}/completed | Get completed results for an order |

---

## Functional Flow

1. **Test Master** — Admin defines available lab tests (name, code, sample type, normal range, price). Tests can be searched and soft-deleted.

2. **Test Order** — Reception creates a patient order by selecting a test from the master list. A unique order number (`LAB-<timestamp>-<uuid>`) is auto-generated. Orders are listed with All/Today tabs.

3. **Result Entry** — Lab technician selects an order, enters the result value and optional notes, saves it (status: PENDING). The technician then clicks "Mark Completed" which sets the result and the linked order to COMPLETED status and records the completion timestamp.
