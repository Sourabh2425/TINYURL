# 🔗 TINYURL – URL Shortener & Analytics

A scalable and secure URL Shortener REST API built with Spring Boot.
The application supports custom short links, JWT authentication,
Redis caching, asynchronous click tracking using Apache Kafka,
QR code generation, and URL analytics.

---

## 📌 Features

- User Registration and Login
- JWT Authentication and Refresh Tokens
- BCrypt Password Encryption
- Random 7-Character Short URL Generation
- Custom URL Aliases
- URL Expiration
- Redis Caching for Faster Redirection
- Apache Kafka for Asynchronous Click Tracking
- QR Code Generation in PNG Format
- URL Click Analytics
- User-Specific URL Management
- Secure REST APIs

---

## 🛠️ Technology Stack

| Technology | Purpose |
|------------|---------|
| Java 25 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Security | Authentication and Authorization |
| JWT | Token-Based Authentication |
| Spring Data JPA | Database Operations |
| MySQL | Persistent Data Storage |
| Redis | Caching |
| Apache Kafka | Asynchronous Event Processing |
| ZXing | QR Code Generation |
| Maven | Build and Dependency Management |

---

## 🏗️ System Architecture

```mermaid
flowchart TD
    A[Client] --> B[Spring Boot REST API]
    B --> C[Spring Security - JWT]
    C --> D[URL Management Service]
    D --> E[(MySQL Database)]
    D --> F[(Redis Cache)]
    D --> G[QR Code Generator]
    D --> H[Kafka Producer]
    H --> I[Kafka Topic]
    I --> J[Kafka Consumer]
    J --> E
```

---

## ⚙️ How It Works

### URL Shortening

1. User registers and logs in.
2. The application generates JWT tokens.
3. The authenticated user submits a long URL.
4. The system generates a unique short code or accepts a custom alias.
5. The short URL is stored in MySQL.
6. A QR code is generated for the short URL.

### URL Redirection

1. A user accesses the short URL.
2. The application checks the Redis cache.
3. If the URL is not cached, the application retrieves it from MySQL.
4. The URL is cached for up to 30 minutes.
5. A click event is published to Apache Kafka.
6. The user is redirected to the original URL with HTTP 302.

### Click Analytics

1. Kafka Producer publishes click events.
2. Kafka Consumer receives events asynchronously.
3. Click information is stored in MySQL.

Tracked information includes:

- Click Timestamp
- Referrer
- User Agent
- Click Count

---

## 📂 Project Structure

```text
TINYURL/
├── .mvn/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   │       └── application.yml
│   └── test/
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

---

## 🚀 Getting Started

### 1. Prerequisites

Ensure the following software is installed:

- Java JDK 25
- MySQL
- Redis
- Apache Kafka
- Maven or Maven Wrapper
- Git
- Postman (Optional)

### 2. Clone the Repository

```bash
git clone https://github.com/Sourabh2425/TINYURL.git
```

```bash
cd TINYURL
```

### 3. Configure MySQL Database

Create a database:

```sql
CREATE DATABASE my_db;
```

### 4. Configure Environment Variables

Never expose database passwords or JWT secrets in source code.

#### Windows PowerShell

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_password"
$env:SECRET_KEY="your-secure-random-secret-key"
$env:SPRING_JPA_HIBERNATE_DDL_AUTO="update"
```

#### Linux / macOS

```bash
export DB_USERNAME=root
export DB_PASSWORD=your_password
export SECRET_KEY=your-secure-random-secret-key
export SPRING_JPA_HIBERNATE_DDL_AUTO=update
```

Use a strong, randomly generated JWT secret of at least 32 bytes
for HS256 signing.

### 5. Start Required Services

| Service | Port |
|---------|------|
| Spring Boot | 8080 |
| MySQL | 3306 |
| Redis | 6379 |
| Apache Kafka | 9092 |

Ensure all services are running before starting the application.

### 6. Run the Application

**Windows**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS**

```bash
./mvnw spring-boot:run
```

Application URL:

```text
http://localhost:8080
```

### 7. Ensure Unique Short Codes

If a unique constraint is not already defined in the database,
add one to prevent duplicate short codes:

```sql
ALTER TABLE urls ADD UNIQUE (short_code);
```

---

## 📡 REST API Endpoints

### Authentication APIs

| Method | Endpoint | Authentication |
|--------|----------|----------------|
| POST | `/api/auth/signup` | No |
| POST | `/api/auth/login` | No |
| POST | `/api/auth/refresh` | No |

### URL Management APIs

| Method | Endpoint | Authentication |
|--------|----------|----------------|
| POST | `/api/url` | Yes |
| GET | `/api/url` | Yes |
| DELETE | `/api/url/{id}` | Yes |
| GET | `/api/url/{id}/qr` | Yes |
| GET | `/{code}` | No |

---

## 🔐 Authentication

Protected endpoints require a valid JWT access token.

```http
Authorization: Bearer <access_token>
```

---

## 🧪 API Testing

### 1. User Registration

**POST** `/api/auth/signup`

```json
{
  "email": "user@example.com",
  "password": "password123"
}
```

### 2. User Login

**POST** `/api/auth/login`

```json
{
  "email": "user@example.com",
  "password": "password123"
}
```

### 3. Create Short URL

**POST** `/api/url`

**Headers:**

```http
Authorization: Bearer <access_token>
Content-Type: application/json
```

**Request Body:**

```json
{
  "longUrl": "https://github.com/Sourabh2425",
  "customAlias": "my-github"
}
```

**Example Short URL:**

```text
http://localhost:8080/my-github
```

### 4. Get All User URLs

**GET** `/api/url`

### 5. Delete URL

**DELETE** `/api/url/{id}`

### 6. Generate QR Code

**GET** `/api/url/{id}/qr`

Returns the QR code in PNG format.

### 7. Redirect Short URL

**GET** `/{code}`

Redirects the user to the original URL.

---

## ⚡ Redis Caching

Redis is used to improve URL redirection performance.

- Reduces database queries.
- Provides faster URL lookups.
- Supports automatic cache expiration.
- Cache duration is up to 30 minutes.

---

## 📨 Apache Kafka Integration

Kafka enables asynchronous click event processing.

### Kafka Components

- Kafka Producer
- Kafka Consumer
- Click Event
- Kafka Topic: `click-events`

### Event Flow

```mermaid
flowchart LR
    A[URL Redirect] --> B[Kafka Producer]
    B --> C[Click Events Topic]
    C --> D[Kafka Consumer]
    D --> E[MySQL]
```

### Benefits

- Asynchronous processing
- Reduced coupling
- Improved scalability
- Non-blocking click tracking

---

## 🔒 Security

- JWT-Based Authentication
- Refresh Token Authentication
- BCrypt Password Hashing
- User-Level Authorization
- Protected REST Endpoints
- Secure Environment Variables
- URL Ownership Validation

---

## 📈 Future Enhancements

- [ ] Advanced Click Analytics Dashboard
- [ ] Docker Compose Integration
- [ ] Rate Limiting
- [ ] Swagger / OpenAPI Documentation
- [ ] GitHub Actions CI/CD
- [ ] Geographic Click Analytics
- [ ] Admin Dashboard
- [ ] Cloud Deployment
- [ ] Automated Integration Testing

---

## 👨‍💻 Author

**Sourabh Sadalge**

Java Backend Developer

GitHub: [Sourabh2425](https://github.com/Sourabh2425)

---

## ⭐ Support

If you find this project useful, consider giving it a star.