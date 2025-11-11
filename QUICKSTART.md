# Dhaara AI - Quick Start Guide

Get the Dhaara AI platform running in minutes!

## 🎯 Prerequisites Checklist

- [ ] Java 21+ installed (`java -version`)
- [ ] Maven 3.6+ installed (`mvn -version`)
- [ ] MySQL 8.0+ installed and running
- [ ] Node.js 18+ installed (`node -version`)
- [ ] npm installed (`npm -version`)

## ⚡ Quick Setup (5 Steps)

### Step 1: Database Setup (1 minute)

```bash
# Create database using MySQL
mysql -u root -pankit
CREATE DATABASE Dhaara AI_db;
EXIT;
```

**Note:** The database will be created automatically if it doesn't exist (configured with `createDatabaseIfNotExist=true`).

### Step 2: Start Backend (2 minutes)

```bash
# Navigate to backend
cd Dhaara AI-backend

# Update database credentials if needed
# Edit: src/main/resources/application.properties
# Change: spring.datasource.username and spring.datasource.password

# Build and run
mvn clean install
mvn spring-boot:run
```

✅ Backend running at: `http://localhost:8080`

### Step 3: Start Frontend (2 minutes)

Open a **NEW terminal window**:

```bash
# Navigate to frontend
cd Dhaara AI-frontend

# Install dependencies
npm install

# Start development server
npm run dev
```

✅ Frontend running at: `http://localhost:3000`

### Step 4: Test the Application

1. Open browser: `http://localhost:3000`
2. Click "Sign Up" → "Register as Citizen"
3. Fill the form and register
4. You'll be automatically logged in and redirected to Dashboard!

### Step 5: Explore Features

**As a Citizen:**
- ✅ Create a new case from Dashboard
- ✅ View your cases
- ✅ Browse lawyers in Discover page

**Try Lawyer Account:**
- ✅ Logout and register as Lawyer
- ✅ Add specializations (e.g., "Criminal Law", "Property Law")
- ✅ View your profile in Discover page

## 🎮 Quick Test Credentials

After setup, create test accounts:

**Test Citizen:**
- Email: citizen@test.com
- Password: test123
- Role: CITIZEN

**Test Lawyer:**
- Email: lawyer@test.com
- Password: test123
- Role: LAWYER
- Specializations: Criminal Law, Civil Rights

## 🔍 Verify Everything is Working

### Backend Health Check
```bash
curl http://localhost:8080/api/lawyers
# Should return: [] (empty array if no lawyers yet)
```

### Frontend Check
- Visit: `http://localhost:3000`
- Should see: Dhaara AI homepage with navigation

### Database Check
```bash
mysql -u root -pankit Dhaara AI_db
SHOW TABLES;
# Should show: users, lawyers, cases, reviews, payments tables
EXIT;
```

## 🐛 Common Issues & Fixes

### Issue: Backend won't start
```bash
# Check if MySQL is running
# MacOS: brew services list | grep mysql
# Linux: sudo systemctl status mysql
# Windows: Check Services for MySQL

# If not, start it:
# MacOS: brew services start mysql
# Linux: sudo systemctl start mysql
# Windows: Start from Services
```

### Issue: Port 8080 already in use
```bash
# Find process using port 8080
# MacOS/Linux:
lsof -i :8080
kill -9 <PID>

# Windows:
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

### Issue: Port 3000 already in use
```bash
# Frontend will prompt to use 3001, say Yes
# Or kill the process on 3000 (same as above)
```

### Issue: Database connection failed
```bash
# Verify MySQL is running
mysql -u root -pankit -e "SELECT VERSION();"

# Check credentials in application.properties match your setup
# Username: root
# Password: ankit
```

### Issue: Frontend can't connect to backend
- Verify backend is running on port 8080
- Check browser console for errors
- Ensure CORS is configured (already done in code)

## 📚 API Endpoints Reference

### Public Endpoints
- `POST /api/auth/register` - Register user
- `POST /api/auth/login` - Login
- `GET /api/lawyers` - Browse lawyers

### Protected Endpoints (Require JWT Token)
- `POST /api/cases` - Create case
- `GET /api/cases/my` - Get my cases

## 🎨 Project Structure Overview

```
Dhaara AI/
├── Dhaara AI-backend/          # Spring Boot API
│   ├── src/main/java/
│   │   └── com/Dhaara AI/
│   │       ├── controller/    # REST endpoints
│   │       ├── service/       # Business logic
│   │       ├── repository/    # Database access
│   │       ├── entity/        # JPA entities
│   │       ├── dto/           # Data transfer objects
│   │       └── security/      # JWT & auth
│   └── src/main/resources/
│       └── application.properties
│
└── Dhaara AI-frontend/         # Next.js App
    ├── app/                   # Pages (App Router)
    │   ├── dashboard/         # User dashboard
    │   ├── discover/          # Find lawyers
    │   ├── login/             # Login page
    │   └── register/          # Registration
    ├── components/            # React components
    └── lib/                   # Utils & services
        ├── api-service.ts     # API client
        └── auth-context.tsx   # Auth state
```

## 🚀 Next Steps

1. **Create sample data**: Register multiple lawyers with different specializations
2. **Test workflows**: Create cases, browse lawyers, check dashboard
3. **Customize**: Update branding, colors, and content
4. **Deploy**: See main README for production deployment

## 📞 Need Help?

- Backend docs: `Dhaara AI-backend/README.md`
- Frontend docs: `Dhaara AI-frontend/README.md`
- Main docs: `README.md`

## 🎉 Success!

If you can:
- ✅ Register a user
- ✅ Login and see dashboard
- ✅ Create a case (as citizen)
- ✅ View lawyers in discover page

**Congratulations!** Your Dhaara AI MVP is running successfully! 🎊

