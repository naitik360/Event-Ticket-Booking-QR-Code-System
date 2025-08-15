# 🎟️ Event Ticket Booking & QR Code System

A **Spring Boot 3** backend application for managing events, selling tickets, generating QR codes for each ticket, and handling check-ins.  
This project demonstrates **DTO usage, validations, exception handling, JPA relationships, Swagger documentation, and QR code generation** — making it a strong portfolio project.

---

## 🚀 Features
- **Event Management** – Create & list events with details (date, venue, price).
- **Ticket Purchase** – Users can purchase multiple tickets for an event.
- **QR Code Generation** – Each ticket is assigned a unique QR code.
- **Ticket Check-in** – Scan QR codes to mark tickets as checked-in.
- **Validation** – Ensures correct data input using `@Valid` annotations.
- **Swagger API Docs** – Built-in API testing & documentation.
- **MySQL Database** – Persistent storage for events, orders, and tickets.

---

## 🏗️ Tech Stack
- **Backend:** Spring Boot 3, Spring Data JPA, Spring Validation
- **Database:** MySQL
- **QR Code:** ZXing
- **Documentation:** Springdoc OpenAPI (Swagger UI)
- **Build Tool:** Maven
- **Language:** Java 17

---

## Project Structure
```plaintext
EventBookingApplication/
├── controller/         # REST API endpoints
├── dto/                # Data Transfer Objects
├── entity/             # JPA Entities (Event, Order, Ticket, User)
├── repository/         # Spring Data JPA Repositories
├── service/            # Business logic
├── exception/          # Custom exception handling
└── EventBookingApplication.java


---

## ⚙️ Setup & Installation

### 1️⃣ Clone the Repository
```bash
git clone https://github.com/yourusername/EventBookingApplication.git
cd EventBookingApplication

## 2️⃣ Configure MySQL Database

Create a database in MySQL:

CREATE DATABASE eventdb;


## 3️⃣ Update application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/eventdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Swagger
springdoc.api-docs.path=/api-docs
springdoc.swagger-ui.path=/swagger-ui.html


## 4️⃣ Install Dependencies & Run
mvn clean install
mvn spring-boot:run


## 4️⃣ Install Dependencies & Run
mvn clean install
mvn spring-boot:run

## 📌 API Endpoints
Method	Endpoint	Description	Request Body
POST	/api/events	Create a new event	{ "name": "Rock Concert", "date": "2025-08-20T18:00:00", "venue": "City Hall", "price": 500.0 }
GET	/api/events	Get all events	None
POST	/api/orders/purchase	Purchase tickets	{ "name": "John Doe", "email": "john@example.com", "phone": "9876543210", "eventId": 1, "quantity": 2 }
GET	/api/tickets/{code}/qr	Get ticket QR code	None
POST	/api/tickets/{code}/check-in	Check-in ticket	None
📌 API Examples
🎯 Create a New Event

POST /api/events

{
  "name": "Rock Concert",
  "date": "2025-08-20T18:00:00",
  "venue": "City Hall",
  "price": 500.0
}


Response:

{
  "id": 1,
  "name": "Rock Concert",
  "date": "2025-08-20T18:00:00",
  "venue": "City Hall",
  "price": 500.0
}

🛒 Purchase Tickets

POST /api/orders/purchase

{
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "9876543210",
  "eventId": 1,
  "quantity": 2
}


Response:

{
  "tickets": [
    "a1d940ad-265b-49fc-9795-4244e9d763e7",
    "f26fa0b2-2f75-4aa8-b4b5-474804b831b0"
  ],
  "status": "PAID",
  "orderId": 1
}

## 🎟️ Get Ticket QR Code

GET /api/tickets/a1d940ad-265b-49fc-9795-4244e9d763e7/qr
Response: PNG QR code image

## 🏁 Check-In Ticket

POST /api/tickets/a1d940ad-265b-49fc-9795-4244e9d763e7/check-in
Response (Success):

"✅ Ticket Checked-in Successfully"


Response (Already Checked-In):

"⚠️ Ticket Already Used"


Response (Invalid Ticket):

"❌ Ticket Not Found"

📷 QR Code Workflow

When an order is placed, the system generates UUID-based ticket codes.

Each ticket has a QR code that encodes this unique code.

At the event, scanning the QR sends the code to /api/tickets/{code}/check-in.

If valid & unused, the ticket is marked as checked-in.

## 🛠️ Entities

User – Represents the ticket buyer.

Event – Contains event details like date, venue, and ticket price.

Order – Links a user with an event, quantity, total amount, and status.

Ticket – Each purchased seat with a unique QR code and status.

## 📖 Swagger Documentation

Once the app is running, access Swagger UI at:

http://localhost:8080/swagger-ui.html


Test all APIs directly from your browser.

## 📜 License

This project is licensed under the MIT License.
