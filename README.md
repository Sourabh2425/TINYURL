# TINYURL

URL Shortener, Branded Short Links &amp; Analytics

A URL shortener REST API built with Spring Boot. Signed-in users create short links, optionally with a custom alias and expiry date, get a QR code for each link and see its click count.

Features
Signup and login with JWT access tokens and refresh tokens; passwords hashed with BCrypt
Random 7-character short codes or a custom alias
Optional link expiry
Redirects cached in Redis (up to 30 minutes)
Click events (time, referrer, user agent) sent through Kafka and saved to MySQL
QR code (PNG) for each short link
Users can list, delete and get QR codes for only their own links
Tech stack

Java 25, Spring Boot, Spring Security, Spring Data JPA, MySQL, Redis, Apache Kafka, ZXing, Maven

How it works
GET /{code} looks up the long URL in Redis, then in MySQL if it is not cached.
The app publishes a click event to the click-events Kafka topic and redirects with status 302.
A Kafka consumer saves the click to MySQL.
Run locally
1. Requirements
   JDK 25
   MySQL on port 3306
   Redis on port 6379
   Kafka on port 9092

If you have Docker, you can start all three services like this:

bash
docker run -d --name mysql -p 3306:3306 -e MYSQL_ROOT_PASSWORD=change-me -e MYSQL_DATABASE=my_db mysql:8
docker run -d --name redis -p 6379:6379 redis
docker run -d --name kafka -p 9092:9092 apache/kafka

Without Docker, install them and create the database with CREATE DATABASE my_db;.

2. Set environment variables

Linux or macOS:

bash
export DB_USERNAME=root
export DB_PASSWORD=change-me
export SECRET_KEY=replace-with-a-random-string-of-at-least-32-characters
export SPRING_JPA_HIBERNATE_DDL_AUTO=update

Windows PowerShell:

powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="change-me"
$env:SECRET_KEY="replace-with-a-random-string-of-at-least-32-characters"
$env:SPRING_JPA_HIBERNATE_DDL_AUTO="update"

SPRING_JPA_HIBERNATE_DDL_AUTO=update creates the tables on first run.

3. Start the app
   bash
   git clone https://github.com/Sourabh2425/TINYURL.git
   cd TINYURL
   ./mvnw spring-boot:run        # Windows: .\mvnw.cmd spring-boot:run

The API runs at http://localhost:8080.

4. Make short codes unique

After the first run, execute this once in MySQL so two links cannot share a code or alias:

sql
ALTER TABLE urls ADD UNIQUE (short_code);
API
Method	Path	Login needed	Purpose
POST	/api/auth/signup	No	Create an account
POST	/api/auth/login	No	Get tokens
POST	/api/auth/refresh	No	Get new tokens using a refresh token
POST	/api/url	Yes	Create a short link
GET	/api/url	Yes	List your links with click counts
DELETE	/api/url/{id}	Yes	Delete a link
GET	/api/url/{id}/qr	Yes	Download the QR code
GET	/{code}	No	Redirect to the long URL

For protected endpoints, send the access token as Authorization: Bearer <token>.

Example
bash
curl -X POST http://localhost:8080/api/auth/signup \
-H "Content-Type: application/json" \
-d '{"email":"you@example.com","password":"password123"}'

curl -X POST http://localhost:8080/api/auth/login \
-H "Content-Type: application/json" \
-d '{"email":"you@example.com","password":"password123"}'

curl -X POST http://localhost:8080/api/url \
-H "Content-Type: application/json" \
-H "Authorization: Bearer <token>" \
-d '{"longUrl":"https://github.com/Sourabh2425","customAlias":"my-github"}'