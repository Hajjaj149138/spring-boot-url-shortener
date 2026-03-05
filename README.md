# Public URL Shortener Service (Spring Boot & PostgreSQL)

A robust and efficient Backend API built with **Spring Boot** and **PostgreSQL** that allows users to shorten long URLs with a custom validity period. This project demonstrates RESTful API design, database persistence, and business logic implementation.

---

## 🛠️ Tech Stack
* **Language:** Java 17
* **Framework:** Spring Boot 3.x
* **Database:** PostgreSQL
* **ORM:** Spring Data JPA (Hibernate)
* **Tooling:** Lombok, Maven, Postman (for testing)

---

## ✨ Features & Requirements Covered
1. **Dual Endpoints**: Implemented `POST /api/shorten` for creation and `GET /r/{shortCode}` for retrieval.
2. **Flexible Validity**: Users can set an expiration date using ISO format (e.g., `2026-12-31T23:59:59`).
3. **Unique Short Codes**: Generates random, unique strings (max 10 characters) for every URL.
4. **Persistent Storage**: Full integration with **PostgreSQL** to ensure data persistence.
5. **Expiry Logic**: Automatically validates the current time. Returns `"url expired"` message if the link is no longer valid.
6. **Input Validation**: Handles invalid dates and prevents duplicate processing for the same original URL.

---

## ⚙️ Local Setup Instructions

### 1. Database Configuration
Create a database in your PostgreSQL (via pgAdmin or SQL Shell):
```sql
CREATE DATABASE url_shortener_db;
2. Application Properties Setup
Update the src/main/resources/application.properties file with your credentials:

Properties
# Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/url_shortener_db
spring.datasource.username=postgres
spring.datasource.password=your_password_here

# JPA/Hibernate Settings
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
Note: Replace your_password_here with your actual PostgreSQL password.

3. Run the Application
Open the project in IntelliJ IDEA.

Run the UrlShortenerServiceApplication.java file.

The server will start on http://localhost:8080.

🚀 API Documentation & Testing (Postman)
A. Create a Shortened URL
Endpoint: POST /api/shorten

Body (JSON):

JSON
{
  "originalUrl": "[https://www.facebook.com/hajjaj.vau.pro](https://www.facebook.com/hajjaj.vau.pro)",
  "validity": "2026-12-31T23:59:59"
}
B. Retrieve Original URL
Endpoint: GET /r/{shortCode}

Example: http://localhost:8080/r/597ad98f

Error: Returns "url expired" with status 410 Gone if the link has passed its validity date.

📂 Project Structure
Plaintext
src/main/java/com/hajjaj/urlshortenerservice/
├── controller/   # API Endpoints
├── service/      # Business Logic (Shortening & Expiry)
├── repository/   # Database Queries
├── entity/       # Database Table Mapping
├── dto/          # Data Transfer Objects
└── exception/    # Custom Error Handling