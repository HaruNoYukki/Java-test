# 🚀 Fullstack Task Management System

### Technical Assessment Project

A decoupled Task Management application featuring a **React** frontend, a **Node.js Gateway/BFF**, and a **Java Spring Boot** core backend. This project demonstrates proficiency in microservices architecture, cross-language communication, and robust automated testing.

---

## 🏗 Architecture Overview

The system follows the **BFF (Backend for Frontend)** pattern to ensure scalability and security:

*   **⚛️ Frontend (React/Vite):** A modern UI that interacts solely with the Node.js Gateway.
*   **🟢 Gateway (Node.js/Express):** Handles request validation, health monitoring, and routes traffic to the internal Java service.
*   **☕ Core Backend (Java/Spring Boot):** Manages business logic and persistence using a JSON-based data store.

---

## 🛠 Tech Stack

| Layer | Technology | Role |
| :--- | :--- | :--- |
| **Frontend** | React 18, Vite, Tailwind CSS | User Interface |
| **Gateway** | Node.js 20+, Express | API Gateway & Proxy |
| **Backend** | Java 11, Spring Boot 2.7.18 | Core Business Logic |
| **Build Tools** | Maven 3.6+ | Dependency Management |
| **Testing** | JUnit 5, Node.js Native Runner | Quality Assurance |
| **Persistence** | JSON File System | Thread-safe Storage |

---

## 🚀 Getting Started

### Prerequisites
*   **Node.js** v18 or higher
*   **Java JDK** 11
*   **Maven** 3.6+

### Installation & Setup

#### 1. Java Backend
```bash
cd java-backend
mvn clean install
mvn spring-boot:run
```
*Running on: `http://localhost:8080`*

#### 2. Node Gateway
```bash
cd node-backend
npm install
npm start
```
*Running on: `http://localhost:3000`*

#### 3. Frontend
```bash
cd react-frontend
npm install
npm run dev
```
*Running on: `http://localhost:5173`*

---

## 📖 API Documentation

### Health & Monitoring
| Endpoint | Method | Description | Success Response |
| :--- | :--- | :--- | :--- |
| `/health` | `GET` | Checks Node and Java service status | `200 OK` |

### Task Management
| Endpoint | Method | Description | Status Codes |
| :--- | :--- | :--- | :--- |
| `/api/tasks` | `GET` | Get all tasks. Supports filters: `status`, `userId` | `200 OK` |
| `/api/tasks` | `POST` | Create a new task. Requires `title` | `201 Created`, `400 Bad Request` |
| `/api/tasks/:id` | `PUT` | Partially update a task | `200 OK`, `404 Not Found` |

---

## 🧪 Testing Suite

### ☕ Java Unit Tests
Focuses on the `DataStore` logic, ensuring thread safety and data integrity.
*   **Command:** `mvn test`
*   **Highlight:** Uses an isolated `test_data.json` environment to prevent production data corruption.

### 🟢 Node.js Integration Tests
Focuses on HTTP endpoints, middleware validation, and error handling.

Note: The Java backend must be running for the integration tests to pass, as they validate the end-to-end communication between the Gateway and the core service

*   **Command:** `npm test` (Runs `node --test`)
*   **Coverage:**
    *   Endpoint validation (Happy Path).
    *   Malformed JSON handling (Edge Case).
    *   404 Routing for unknown resources (Error Case).

---

## 🧠 Design Decisions & Architectural Rationale

### 1. The BFF (Backend for Frontend) Pattern
Instead of exposing the Java backend directly, we implemented a Node.js Gateway for:
*   **Separation of Concerns:** Node.js handles edge responsibilities (Rate Limiting, Validation, CORS) while Java remains a pure logic engine.
*   **Asynchronous Processing:** Node’s non-blocking I/O is ideal for proxying requests.
*   **Response Tailoring:** Allows data aggregation from multiple services in the future.

### 2. High-Concurrency Java Backend
Built using Spring Boot 2.7, prioritizing thread safety:
*   **Thread-Safe Collections:** `ConcurrentHashMap` avoids manual synchronization while preventing `ConcurrentModificationException`.
*   **Atomic Operations:** IDs managed via `AtomicInteger` for unique identifiers without DB-level locking.
*   **JSR-303 Validation:** Ensures data integrity before persistence.

### 3. Zero-Dependency Persistence Strategy
JSON File Persistence chosen for:
*   **Portability:** Entirely self-contained; no SQL/NoSQL DB configuration required.
*   **Atomic Saves:** State is rewritten atomically to mimic basic ACID transactions.
*   **Seed Data:** Automatic detection and seeding of initial data for a "Ready-to-Test" experience.

### 4. Resilient Testing Philosophy
*   **Mocking via Injection:** `DataStore` refactored for `filePath` injection to use a sandbox.
*   **Native Node.js Test Runner:** Eliminates heavy frameworks like Jest, reducing overhead.
*   **Ephemeral Ports:** Tests bind to `PORT 0` to avoid `EADDRINUSE` conflicts.

---

## ✅ Candidate Checklist Alignment
*   [x] Appropriate HTTP status codes (200, 201, 400, 404).
*   [x] Java naming conventions and package organization.
*   [x] Thread-safe persistence using Atomic types and Concurrent collections.
*   [x] Comprehensive error handling preventing internal leaks.
*   [x] Detailed Javadoc on core service methods.
