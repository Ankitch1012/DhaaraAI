# Dhaara AI Legal Platform - MVP

A complete, production-ready legal platform connecting citizens with verified lawyers. This MVP consists of two separate applications: a Spring Boot REST API backend and a Next.js web frontend.

## 🏗️ Project Structure

```
Dhaara AI/
├── Dhaara AI-backend/     # Spring Boot REST API
└── Dhaara AI-frontend/    # Next.js Web Application
```

## 🚀 Quick Start

### Prerequisites

**Backend:**
- Java 21+
- Maven 3.6+
- MySQL 8.0+

**Frontend:**
- Node.js 18+
- npm or yarn

### Backend Setup

1. **Create MySQL Database**
   ```bash
   mysql -u root -pankit
   CREATE DATABASE Dhaara AI_db;
   EXIT;
   ```
   
   Or the database will be created automatically if it doesn't exist.

2. **Configure Database**
   Edit `Dhaara AI-backend/src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/Dhaara AI_db?createDatabaseIfNotExist=true
   spring.datasource.username=root
   spring.datasource.password=ankit
   ```

3. **Run Backend**
   ```bash
   cd Dhaara AI-backend
   mvn clean install
   mvn spring-boot:run
   ```
   
   Backend will start at `http://localhost:8080`

### Frontend Setup

1. **Install Dependencies**
   ```bash
   cd Dhaara AI-frontend
   npm install
   ```

2. **Run Frontend**
   ```bash
   npm run dev
   ```
   
   Frontend will start at `http://localhost:3000`

## 📋 Features

### Backend (Spring Boot)

✅ **Modular Monolith Architecture**
- Controller-Service-Repository pattern
- Clean separation of concerns

✅ **Security**
- JWT-based authentication
- BCrypt password hashing
- CORS configured for frontend
- Role-based access control

✅ **Database Entities**
- User (with roles: CITIZEN, LAWYER, ADMIN)
- Lawyer (profiles with specializations, ratings)
- Case (legal case management)
- Review (lawyer reviews)
- Payment (payment tracking)

✅ **REST API Endpoints**
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User authentication
- `POST /api/cases` - Create case
- `GET /api/cases/my` - Get user's cases
- `GET /api/lawyers` - Search lawyers
- `GET /api/lawyers/{id}` - Get lawyer details

✅ **Quality Features**
- Global exception handling
- DTO pattern for data transfer
- Lombok for boilerplate reduction
- Validation annotations
- MySQL with JPA/Hibernate

### Frontend (Next.js)

✅ **Modern React Application**
- Next.js 14+ App Router
- TypeScript for type safety
- Tailwind CSS for styling
- Responsive design

✅ **Authentication System**
- Login/Register pages
- JWT token management
- Protected routes
- Auth context provider

✅ **User Roles**
- **Citizen Registration**: Basic user registration
- **Lawyer Registration**: Extended form with specializations, experience, bio

✅ **Core Pages**
- **Home**: Landing page with features
- **Login**: User authentication
- **Register (Citizen/Lawyer)**: Role-specific registration
- **Dashboard**: 
  - Citizen view: Create and manage cases
  - Lawyer view: View assigned cases
- **Discover**: Search and browse lawyers by specialization

✅ **Integration**
- Axios API client
- Automatic JWT token attachment
- Error handling and redirects
- API configured for `http://localhost:8080/api`

## 🎯 User Flows

### Citizen Flow
1. Register as Citizen
2. Login
3. Navigate to Dashboard
4. Create a new case
5. View case status
6. Browse lawyers in Discover page

### Lawyer Flow
1. Register as Lawyer (with specializations and credentials)
2. Login
3. Navigate to Dashboard
4. View assigned cases
5. Profile visible in Discover page

## 🔐 Security

- **Backend**: 
  - JWT tokens with 24-hour expiration
  - Spring Security with stateless sessions
  - Password encryption with BCrypt
  - CORS whitelist for `http://localhost:3000`

- **Frontend**:
  - Token stored in localStorage
  - Automatic token attachment to requests
  - Auto-redirect on authentication failure
  - Protected route components

## 📊 Database Schema

The backend automatically creates tables on startup:

- **users**: User accounts with roles
- **lawyers**: Lawyer profiles with specializations
- **cases**: Legal cases with status tracking
- **reviews**: Ratings and reviews for lawyers
- **payments**: Payment transaction records

## 🛠️ Technology Stack

### Backend
- Java 21
- Spring Boot 3.2
- Spring Security + JWT
- Spring Data JPA
- MySQL
- Lombok
- Maven

### Frontend
- Next.js 14+
- React 18
- TypeScript
- Tailwind CSS
- Axios
- Node.js

## 📝 API Documentation

### Authentication

**Register**
```http
POST /api/auth/register
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "password123",
  "fullName": "John Doe",
  "phone": "1234567890",
  "role": "CITIZEN"
}
```

**Login**
```http
POST /api/auth/login
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "password123"
}
```

### Cases (Requires Authentication)

**Create Case**
```http
POST /api/cases
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "Property Dispute",
  "description": "Need legal help",
  "category": "Property Law",
  "priority": "HIGH",
  "location": "Mumbai"
}
```

**Get My Cases**
```http
GET /api/cases/my
Authorization: Bearer <token>
```

### Lawyers

**Search Lawyers**
```http
GET /api/lawyers?specialization=Criminal%20Law
```

## 🚦 Running Tests

**Backend**
```bash
cd Dhaara AI-backend
mvn test
```

**Frontend**
```bash
cd Dhaara AI-frontend
npm test
```

## 📦 Building for Production

**Backend**
```bash
cd Dhaara AI-backend
mvn clean package
java -jar target/Dhaara AI-backend-1.0.0.jar
```

**Frontend**
```bash
cd Dhaara AI-frontend
npm run build
npm start
```

## 🎨 Customization

- **Backend Port**: Change in `application.properties` (`server.port`)
- **Frontend Port**: Modify in `package.json` scripts
- **Database**: Update connection in `application.properties`
- **JWT Secret**: Change `jwt.secret` in `application.properties`
- **Theme Colors**: Customize in `tailwind.config.js`

## 📖 Additional Documentation

- [Backend README](Dhaara AI-backend/README.md)
- [Frontend README](Dhaara AI-frontend/README.md)

## 🐛 Troubleshooting

**Backend won't start:**
- Ensure MySQL is running
- Check database credentials
- Verify Java 21+ is installed

**Frontend can't connect to backend:**
- Verify backend is running on port 8080
- Check CORS configuration
- Ensure API_BASE_URL is correct

**Authentication issues:**
- Clear localStorage
- Check JWT token expiration
- Verify credentials

## 🔄 Future Enhancements

- Real-time chat between citizens and lawyers
- Payment gateway integration
- Document upload functionality
- Email notifications
- Admin dashboard
- Advanced search filters
- Case assignment workflow
- Review and rating system implementation

## 📄 License

This is an MVP project for demonstration purposes.

## 👥 Support

For issues or questions, please refer to the individual README files in each project directory.

