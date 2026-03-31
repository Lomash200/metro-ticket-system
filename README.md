# 🚇 Metro Ticket Booking System + Gmail Integration

## 📌 Overview

This is a **Full Stack Application** built using **Spring Boot (Java)** with a simple frontend.
It includes a metro ticket booking system and Gmail API integration with a dynamic UI.

---

# 🧩 Features

## 🎫 Task 1: Metro Ticket Booking System

* Book tickets between any two stations
* Unique Ticket ID generated
* Ticket expiry: **18 hours**
* Usage rules:

  * ✅ Entry allowed once
  * ✅ Exit allowed once
  * ❌ Exit without entry not allowed
  * ❌ More than 2 uses not allowed
* Price calculated using JSON station data
* Data stored using H2 Database

---

## 📧 Task 2: Gmail API Integration

* Fetch latest emails from Gmail
* Extract:

  * Sender (From)
  * Subject
* OAuth2 authentication used
* Emails displayed in:

  * Console
  * Web UI (table format)

---

## 📊 Frontend

* Simple HTML + JavaScript UI
* Ticket booking interaction
* Gmail emails displayed in table
* Dynamic API integration

---

# 🏗️ Tech Stack

## Backend

* Java
* Spring Boot
* Spring Data JPA
* H2 Database

## Frontend

* HTML
* CSS
* JavaScript

## APIs

* Gmail API (Google Cloud)

---

# 📁 Project Structure

```id="proj123"
ticketsystem/
 ├── frontend/
 │    ├── index.html
 │    └── gmails/
 │         └── index.html
 │
 ├── src/
 │    └── main/
 │         ├── java/com/metro/ticketsystem/
 │         │    ├── config/
 │         │    ├── controller/
 │         │    ├── dto/
 │         │    ├── exception/
 │         │    ├── gmail/
 │         │    ├── model/
 │         │    ├── repository/
 │         │    ├── service/
 │         │    ├── util/
 │         │    └── TicketsystemApplication.java
 │         │
 │         └── resources/
 │
 ├── tokens/ (ignored)
 ├── target/ (ignored)
 ├── pom.xml
 ├── .gitignore
 └── README.md
```

---

# 🚀 How to Run

## 🔹 Backend

1. Open project in IntelliJ
2. Run:
   TicketsystemApplication.java
3. Server runs at:
   http://localhost:8081

---

## 🔹 Frontend

### Ticket System UI:

Open:
frontend/index.html

### Gmail UI:

Open:
frontend/gmails/index.html

---

## 🔹 Gmail Setup

1. Create project in Google Cloud Console
2. Enable Gmail API
3. Create OAuth Client (Desktop App)
4. Add your Gmail as Test User
5. Place credentials.json in the required path

---

# 📡 API Endpoints

## 🎫 Ticket APIs

* POST /api/ticket
* POST /api/enter/{id}
* POST /api/exit/{id}

## 📧 Gmail API

* GET /gmail/emails

---

# ⚠️ Important Note

**credentials.json is NOT included in this repository for security reasons.**

To run Gmail integration:

1. Generate your own credentials from Google Cloud
2. Download credentials.json
3. Place it in the project path

---

# 🧠 Highlights

* Clean layered architecture (Controller → Service → Repository)
* JSON-based pricing logic
* REST API design
* Gmail OAuth2 integration
* Dynamic frontend rendering

---

# 👨‍💻 Author

**Lomash Badole**
Java Backend Developer

---

---
