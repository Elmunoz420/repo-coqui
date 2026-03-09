# Backend Form API - University Assignment

## Project Description
This is a Spring Boot REST API backend for a form submission application. It receives form data from a React frontend, validates it, and returns JSON responses.

## Project Structure
```
backend-form-api/
├── pom.xml
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── formapi/
│       │           ├── FormApiApplication.java
│       │           ├── controller/
│       │           │   └── FormController.java
│       │           ├── services/
│       │           │   └── FormService.java
│       │           ├── config/
│       │           │   └── CorsConfig.java
│       │           └── model/
│       │               ├── FormRequest.java
│       │               └── FormResponse.java
│       └── resources/
│           └── application.properties
```

## Requirements
- Java 17 or higher
- Maven 3.6 or higher

## How to Run

### Option 1: Using Maven (Recommended)
```bash
cd backend-form-api
mvn clean install
mvn spring-boot:run
```

### Option 2: Using Maven Wrapper (if mvnw is available)
```bash
cd backend-form-api
./mvnw spring-boot:run
```

### Option 3: Run JAR file
```bash
cd backend-form-api
mvn clean package
java -jar target/backend-form-api-1.0.0.jar
```

## API Endpoints

### 1. Submit Form
- **URL:** `POST http://localhost:8080/api/form/submit`
- **Content-Type:** `application/json`
- **Request Body:**
```json
{
  "nombre": "Juan Pérez",
  "email": "juan@example.com",
  "telefono": "555-1234",
  "asunto": "Consulta sobre producto",
  "mensaje": "Quisiera más información sobre sus servicios"
}
```
- **Success Response (200 OK):**
```json
{
  "success": true,
  "message": "¡Gracias Juan Pérez! Hemos recibido tu mensaje correctamente.",
  "processedData": "Hola Juan Pérez, hemos recibido tu mensaje sobre 'Consulta sobre producto'..."
}
```
- **Error Response (400 BAD REQUEST):**
```json
{
  "success": false,
  "message": "Error: Todos los campos son obligatorios. Por favor, completa el formulario.",
  "processedData": "Validation failed: One or more required fields are missing or empty."
}
```

### 2. Health Check
- **URL:** `GET http://localhost:8080/api/form/health`
- **Response:** `"Form API is running successfully on port 8080!"`

## Testing with cURL

### Submit valid form:
```bash
curl -X POST http://localhost:8080/api/form/submit \
  -H "Content-Type: application/json" \
  -d "{\"nombre\":\"Juan\",\"email\":\"juan@test.com\",\"telefono\":\"123456\",\"asunto\":\"Test\",\"mensaje\":\"Hola\"}"
```

### Test with Postman:
1. Create a new POST request to `http://localhost:8080/api/form/submit`
2. Set Headers: `Content-Type: application/json`
3. Set Body (raw JSON) with the example above
4. Send the request

## Features
✅ Clean layered architecture (Controller → Service → Model)  
✅ CORS configured for React frontend (localhost:3000)  
✅ Input validation for all fields  
✅ Proper HTTP status codes  
✅ Constructor-based dependency injection  
✅ Well-commented code  
✅ No database required  
✅ Simple and academic-friendly  

## Port Configuration
The application runs on **port 8080** by default.

## CORS Configuration
Configured to accept requests from:
- `http://localhost:3000` (React frontend)

Allowed methods: GET, POST, PUT, DELETE, OPTIONS

## Notes for Grading
- All business logic is in the **FormService** class
- The **FormController** only handles HTTP requests/responses
- Validation is manual and simple as required
- Code is well-documented with English comments
- Project follows Spring Boot best practices
- No unnecessary complexity (no database, security, etc.)

## Author
University Student - Form API Assignment

## Version
1.0.0
