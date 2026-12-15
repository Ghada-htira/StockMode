# StockMode – Clothing Inventory Management System

StockMode is a web-based clothing inventory management application developed as part of the Advanced Web Programming course (Master's level). It provides a centralized interface for managing clothing products, categories, inventory levels, and stock operations.

## Features

- **Product Management:** Create, view, update, and manage clothing products.
- **Category Management:** Organize products into categories.
- **Inventory Tracking:** Monitor available quantities and stock levels.
- **Stock Operations:** Record incoming and outgoing stock movements.
- **Low-Stock Alerts:** Identify products whose quantities fall below their configured alert thresholds.
- **Dashboard:** Display key inventory indicators, including product counts, total quantities, stock value, and low-stock alerts.

## Technology Stack

| Component | Technology |
|---|---|
| Frontend | Angular |
| Backend | Spring Boot 3 |
| Programming Language | Java 21 |
| Database | MySQL 8 |
| API Architecture | REST |
| Development Tools | Eclipse IDE, Visual Studio Code, Postman |

## Project Structure

```text
StockMode/
├── backend/          # Spring Boot REST API
├── frontend/         # Angular web application
└── docs/
    └── captures/     # Project screenshots and documentation
```

## Prerequisites

Make sure the following tools are installed:

- Java Development Kit (JDK) 21
- Node.js and npm
- MySQL 8
- Git

## Installation and Setup

### 1. Clone the repository

```bash
git clone <REPOSITORY_URL>
cd StockMode
```

### 2. Configure the database

Create the MySQL database required by the backend and configure the database connection in:

`backend/src/main/resources/application.properties`

Example configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/stockmode
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD}
```

Set the database credentials before starting the backend.

**Windows PowerShell:**

```powershell
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "YOUR_MYSQL_PASSWORD"
```

### 3. Run the backend

Open a terminal in the backend directory:

```bash
cd backend
```

Start the Spring Boot application:

**Windows:**
```powershell
.\mvnw.cmd spring-boot:run
```

The backend API runs at:

`http://localhost:8080`

### 4. Run the frontend

Open another terminal:

```bash
cd frontend
npm install
npm start
```

The Angular application should be available at:

`http://localhost:4200`

## API

The backend exposes REST endpoints under the `/api` base path.

| Endpoint | Description |
|---|---|
| `GET /api/produits` | Retrieve products |
| `GET /api/dashboard` | Retrieve dashboard statistics |
| `GET /api/produits/{id}` | Retrieve a product |
| `POST /api/produits` | Create a product |
| `POST /api/mouvements` | Record a stock movement |

## Validation and Error Handling

The backend includes validation and business rules to protect inventory consistency, including:

- Preventing duplicate product references.
- Rejecting stock outputs that exceed available quantities.
- Rejecting invalid movement quantities.
- Preventing the deletion of categories that still contain products.
- Returning appropriate HTTP error responses for invalid or missing resources.

## Academic Context

**Project:** StockMode – Clothing Inventory Management System  
**Course:** Advanced Web Programming  
**Level:** Master's Degree (M1)

---

*This project is developed for academic purposes.*