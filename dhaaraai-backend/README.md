# NyayPath Backend

Spring Boot REST API for the NyayPath Legal Platform.

## Technology Stack

- Java 21+ (Works with Java 24!)
- Spring Boot 3.2
- Spring Security with JWT
- Spring Data JPA
- MySQL
- **No Lombok** - Uses standard Java getters/setters for Java 24 compatibility

## Prerequisites

- Java 21 or higher
- Maven 3.6+
- MySQL 8.0+

## Setup

1. **Create MySQL Database**
   ```sql
   CREATE DATABASE nyaypath_db;
   ```
   
   Or the database will be created automatically if it doesn't exist.

2. **Configure Database**
   Update `src/main/resources/application.properties` with your database credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/nyaypath_db?createDatabaseIfNotExist=true
   spring.datasource.username=root
   spring.datasource.password=ankit
   ```

3. **Build and Run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

   The application will start at `http://localhost:8080`

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user (Citizen or Lawyer)
- `POST /api/auth/login` - Login and get JWT token

### Cases
- `POST /api/cases` - Create a new case (Authenticated)
- `GET /api/cases/my` - Get my cases (Authenticated)
- `GET /api/cases/open` - Get all open cases (Authenticated)

### Lawyers
- `GET /api/lawyers` - Search lawyers (with optional specialization filter)
- `GET /api/lawyers/{id}` - Get lawyer by ID

## Sample Request Bodies

### Register Citizen
```json
{
  "email": "citizen@example.com",
  "password": "password123",
  "fullName": "John Doe",
  "phone": "1234567890",
  "role": "CITIZEN"
}
```

### Register Lawyer
```json
{
  "email": "lawyer@example.com",
  "password": "password123",
  "fullName": "Jane Smith",
  "phone": "9876543210",
  "role": "LAWYER",
  "barCouncilNumber": "BAR12345",
  "bio": "Experienced criminal lawyer",
  "specializations": ["Criminal Law", "Civil Rights"],
  "experienceYears": 10,
  "city": "Mumbai",
  "state": "Maharashtra"
}
```

### Login
```json
{
  "email": "citizen@example.com",
  "password": "password123"
}
```

### Create Case
```json
{
  "title": "Property Dispute",
  "description": "Need help with property dispute case",
  "category": "Property Law",
  "priority": "HIGH",
  "location": "Mumbai"
}
```

## Security

- All endpoints except `/api/auth/**` and `/api/lawyers` require JWT authentication
- Include JWT token in Authorization header: `Bearer <token>`
- CORS is configured to allow requests from `http://localhost:3000`

## Database Schema

The application automatically creates the following tables:
- `users` - User accounts
- `lawyers` - Lawyer profiles
- `cases` - Legal cases
- `reviews` - Lawyer reviews
- `payments` - Payment records

