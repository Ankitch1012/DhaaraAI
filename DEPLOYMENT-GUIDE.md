# 🚀 Dhaara AI - Free Deployment Guide

## Complete guide to deploy your application for FREE!

---

## 📋 Quick Overview

### **What We'll Deploy:**
- ✅ **Frontend (Next.js):** Vercel (Free Forever)
- ✅ **Backend (Spring Boot):** Railway / Render (Free Tier)
- ✅ **Database:** Railway PostgreSQL (Free) or Neon (Free)

### **Total Cost:** $0 / month! 🎉

---

## 🎯 Option 1: Best Free Solution (Recommended)

### **Frontend → Vercel (Unlimited Free)**
### **Backend → Railway (500 hours/month free)**
### **Database → Railway PostgreSQL (Free)**

---

## 📦 Prerequisites

### **What You Need:**
1. ✅ GitHub account (free)
2. ✅ Vercel account (free) - https://vercel.com
3. ✅ Railway account (free) - https://railway.app
4. ✅ Your project files (you have them!)

---

## 🚀 Step-by-Step Deployment

## PART 1: Prepare Your Project

### **Step 1: Remove Old Folder (Optional)**

The old `nyaypath-frontend` folder is unnecessary. To remove it:

1. **Close VS Code / Cursor completely**
2. **Close all PowerShell windows**
3. **Open Windows Explorer**
4. **Navigate to:** `D:\All Project\Nyay Path\`
5. **Delete folder:** `nyaypath-frontend`
6. **Reopen your IDE**

### **Step 2: Initialize Git Repository**

```powershell
# Navigate to project root
cd "D:\All Project\Nyay Path"

# Initialize git
git init

# Create .gitignore
New-Item -ItemType File -Path ".gitignore" -Force
```

**Add to `.gitignore`:**
```
# Dependencies
**/node_modules/
**/target/

# Environment
**/.env
**/.env.local
**/.env.*.local

# Build outputs
**/dist/
**/build/
**/.next/

# IDE
**/.idea/
**/.vscode/
**/*.iml

# OS
**/.DS_Store
**/Thumbs.db

# Logs
**/*.log
**/npm-debug.log*

# Maven
**/mvnw
**/mvnw.cmd
**/.mvn/

# Temporary
**/temp/
**/tmp/
```

### **Step 3: Commit Your Code**

```powershell
git add .
git commit -m "Initial commit - Dhaara AI Platform"
```

### **Step 4: Create GitHub Repository**

1. Go to: https://github.com/new
2. Repository name: `dhaara-ai-platform`
3. Description: `AI-powered legal platform with voice assistant and video consultations`
4. **Public** or **Private** (your choice)
5. **DO NOT** initialize with README (you already have one)
6. Click "Create repository"

### **Step 5: Push to GitHub**

```powershell
# Add remote (replace YOUR_USERNAME)
git remote add origin https://github.com/YOUR_USERNAME/dhaara-ai-platform.git

# Push code
git branch -M main
git push -u origin main
```

---

## PART 2: Deploy Backend to Railway

### **Step 1: Sign Up for Railway**

1. Go to: https://railway.app
2. Click "Start a New Project"
3. Sign in with GitHub
4. Authorize Railway

### **Step 2: Create New Project**

1. Click "New Project"
2. Select "Deploy from GitHub repo"
3. Choose your repository: `dhaara-ai-platform`
4. Railway will detect your project

### **Step 3: Configure Backend**

1. **Select the backend folder:**
   - Click on your project
   - Go to Settings → Root Directory
   - Set to: `dhaaraai-backend`

2. **Add Build Command:**
   - Go to Settings → Build Command
   - Set to: `./mvnw clean package -DskipTests`

3. **Add Start Command:**
   - Go to Settings → Start Command
   - Set to: `java -jar target/dhaaraai-backend-1.0.0.jar`

### **Step 4: Add PostgreSQL Database**

1. Click "New" → "Database" → "Add PostgreSQL"
2. Railway automatically creates and links it
3. Database URL is automatically added as environment variable

### **Step 5: Configure Environment Variables**

In Railway Dashboard → Variables, add:

```bash
# Database (auto-configured by Railway)
# DATABASE_URL is automatically set

# JWT
JWT_SECRET=5367566B59703373367639792F423F4528482B4D6251655468576D5A71347437
JWT_EXPIRATION=86400000

# Application
SPRING_PROFILES_ACTIVE=production
SERVER_PORT=8080

# Agora (your credentials)
AGORA_APP_ID=be2644790ccf40e2bbbb49ce26acda03
AGORA_APP_CERTIFICATE=
AGORA_TOKEN_EXPIRATION=3600

# CORS (will update after frontend deployment)
CORS_ALLOWED_ORIGINS=*
```

### **Step 6: Update Backend for Production**

**Update `application.properties`:**

```properties
# Add these lines for production
spring.datasource.url=${DATABASE_URL:jdbc:h2:mem:dhaaraai_db}
spring.datasource.username=${DB_USERNAME:sa}
spring.datasource.password=${DB_PASSWORD:}

# For PostgreSQL in production
spring.jpa.properties.hibernate.dialect=${DB_DIALECT:org.hibernate.dialect.H2Dialect}
spring.jpa.hibernate.ddl-auto=${DDL_AUTO:create-drop}

# CORS for production
cors.allowed.origins=${CORS_ALLOWED_ORIGINS:http://localhost:3000}
```

### **Step 7: Deploy Backend**

1. Commit changes:
```powershell
git add .
git commit -m "Configure for Railway deployment"
git push
```

2. Railway automatically deploys!
3. Wait 3-5 minutes for build
4. Copy your backend URL (e.g., `https://your-app.railway.app`)

---

## PART 3: Deploy Frontend to Vercel

### **Step 1: Sign Up for Vercel**

1. Go to: https://vercel.com
2. Click "Sign Up"
3. Sign in with GitHub
4. Authorize Vercel

### **Step 2: Import Project**

1. Click "Add New..." → "Project"
2. Import your GitHub repository: `dhaara-ai-platform`
3. Vercel detects Next.js automatically

### **Step 3: Configure Frontend**

1. **Framework Preset:** Next.js (auto-detected)
2. **Root Directory:** Change to `dhaaraai-frontend`
3. **Build Command:** `npm run build` (default)
4. **Output Directory:** `.next` (default)

### **Step 4: Add Environment Variables**

In Vercel → Settings → Environment Variables:

```bash
# Backend API (use your Railway URL)
NEXT_PUBLIC_API_URL=https://your-backend.railway.app/api

# Agora
NEXT_PUBLIC_AGORA_APP_ID=be2644790ccf40e2bbbb49ce26acda03

# Vapi (not needed - using Web Speech API)
NEXT_PUBLIC_VAPI_PUBLIC_KEY=bee3cb83-54d0-4148-9940-f08258a39dcd

# Features
NEXT_PUBLIC_ENABLE_VOICE_AI=true
NEXT_PUBLIC_ENABLE_VIDEO_CALLS=true
NEXT_PUBLIC_ENABLE_AI_MATCHING=true
NEXT_PUBLIC_ENABLE_DOCUMENT_GENERATION=true
```

### **Step 5: Update Frontend Config**

**Update `dhaaraai-frontend/lib/config.ts`:**

```typescript
const config = {
  apiUrl: process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080/api',
  
  agora: {
    appId: process.env.NEXT_PUBLIC_AGORA_APP_ID || '',
    tempToken: process.env.NEXT_PUBLIC_AGORA_TEMP_TOKEN || '',
    defaultChannel: 'testRoom',
  },
  
  // ... rest of config
};
```

### **Step 6: Deploy Frontend**

1. Click "Deploy"
2. Vercel builds and deploys (2-3 minutes)
3. You get a URL: `https://dhaara-ai.vercel.app`

### **Step 7: Update Backend CORS**

Go back to Railway → Environment Variables:

```bash
# Update with your Vercel URL
CORS_ALLOWED_ORIGINS=https://dhaara-ai.vercel.app,https://dhaara-ai-*.vercel.app
```

Redeploy backend.

---

## 🎯 Option 2: Alternative Free Platforms

### **Backend Alternatives:**

#### **1. Render.com (Free Tier)**
- 750 hours/month free
- Sleeps after 15 minutes of inactivity
- Easy PostgreSQL setup

**Steps:**
1. Sign up: https://render.com
2. New → Web Service
3. Connect GitHub repo
4. Root directory: `dhaaraai-backend`
5. Build: `./mvnw clean package -DskipTests`
6. Start: `java -jar target/dhaaraai-backend-1.0.0.jar`

#### **2. Fly.io (Free Tier)**
- 3 VMs free
- More control
- PostgreSQL included

**Steps:**
1. Install Fly CLI
2. `fly launch` in backend folder
3. Configure `fly.toml`
4. `fly deploy`

### **Database Alternatives:**

#### **1. Neon (Serverless PostgreSQL)**
- Generous free tier
- Auto-scales to zero
- https://neon.tech

#### **2. ElephantSQL**
- 20MB free PostgreSQL
- https://www.elephantsql.com

#### **3. Supabase**
- 500MB database free
- Includes auth, storage
- https://supabase.com

---

## 📊 Free Tier Comparison

| Platform | Frontend | Backend | Database | Free Tier |
|----------|----------|---------|----------|-----------|
| **Vercel** | ✅ Unlimited | ❌ | ❌ | Best for Frontend |
| **Railway** | ❌ | ✅ 500h/mo | ✅ 512MB | Easiest Setup |
| **Render** | ✅ | ✅ 750h/mo | ✅ | Good Alternative |
| **Fly.io** | ✅ | ✅ 3 VMs | ✅ | Most Control |
| **Neon** | ❌ | ❌ | ✅ 512MB | Best DB |

---

## 🔧 Production Checklist

### **Before Deploying:**

- [ ] Remove `nyaypath-frontend` folder
- [ ] Create `.gitignore` file
- [ ] Update `application.properties` for production
- [ ] Update `config.ts` with environment variables
- [ ] Test locally one more time
- [ ] Commit all changes to Git
- [ ] Push to GitHub

### **Backend Deployment:**

- [ ] Sign up for Railway/Render
- [ ] Create new project
- [ ] Connect GitHub repository
- [ ] Configure root directory
- [ ] Add environment variables
- [ ] Add PostgreSQL database
- [ ] Deploy and test
- [ ] Copy backend URL

### **Frontend Deployment:**

- [ ] Sign up for Vercel
- [ ] Import GitHub repository
- [ ] Configure root directory
- [ ] Add environment variables
- [ ] Add backend URL
- [ ] Deploy and test
- [ ] Copy frontend URL

### **Final Steps:**

- [ ] Update backend CORS with frontend URL
- [ ] Test registration
- [ ] Test login
- [ ] Test voice AI
- [ ] Test video calls
- [ ] Test all features

---

## 🎨 Custom Domain (Optional)

### **Add Your Own Domain:**

#### **Vercel (Frontend):**
1. Go to Project → Settings → Domains
2. Add your domain
3. Update DNS records as instructed
4. SSL certificate is automatic!

#### **Railway (Backend):**
1. Go to Project → Settings → Domains
2. Add custom domain
3. Update DNS records
4. SSL is automatic!

**Example:**
- Frontend: `https://dhaaraai.com`
- Backend: `https://api.dhaaraai.com`

---

## 🐛 Troubleshooting Deployment

### **Backend Won't Start:**

**Check:**
- Build command is correct
- Start command has correct JAR name
- Environment variables are set
- Database is connected

**Logs:**
```bash
# Railway
Check Dashboard → Deployments → View Logs

# Render
Check Dashboard → Logs tab
```

### **Frontend Build Fails:**

**Common Issues:**
- Missing environment variables
- Wrong root directory
- Node version mismatch

**Fix:**
```bash
# Check Node version in Vercel settings
# Should be Node 18 or higher
```

### **CORS Errors:**

**Fix Backend:**
Add frontend URL to CORS configuration:
```properties
cors.allowed.origins=https://your-frontend.vercel.app
```

### **Database Connection Fails:**

**Railway PostgreSQL:**
- URL is auto-configured as `DATABASE_URL`
- Check if database is running
- Verify connection string format

---

## 💡 Pro Tips

### **1. Environment Variables:**
- Never commit API keys to Git
- Use `.env.local` for local development
- Use platform environment variables for production

### **2. Database:**
- Start with H2 for testing deployment
- Switch to PostgreSQL once working
- Always backup before deploying

### **3. Monitoring:**
- Railway has built-in metrics
- Vercel has analytics
- Set up error tracking (Sentry - free tier)

### **4. Costs:**
- Vercel: Unlimited free for personal projects
- Railway: 500 hours = ~20 days/month if always running
- Use "sleep after inactivity" to save hours

### **5. Performance:**
- Enable caching in Vercel
- Use CDN for static assets
- Compress images before upload

---

## 🔄 Continuous Deployment

### **Automatic Deployments:**

Both Vercel and Railway support automatic deployments:

1. **Push to GitHub:**
```powershell
git add .
git commit -m "Add new feature"
git push
```

2. **Automatic Build & Deploy:**
- Vercel rebuilds frontend
- Railway rebuilds backend
- Takes 2-5 minutes

3. **Rollback if Needed:**
- Both platforms keep previous deployments
- Can rollback with one click

---

## 📞 Support

### **Platform Documentation:**
- Vercel: https://vercel.com/docs
- Railway: https://docs.railway.app
- Render: https://render.com/docs

### **Community:**
- Vercel Discord: https://vercel.com/discord
- Railway Discord: https://discord.gg/railway

---

## 🎉 Success Checklist

Once deployed, verify:

- [ ] ✅ Frontend loads at Vercel URL
- [ ] ✅ Backend responds at Railway URL
- [ ] ✅ Can register new account
- [ ] ✅ Can login successfully
- [ ] ✅ Can create cases
- [ ] ✅ Voice AI works (browser-based, no backend needed)
- [ ] ✅ Video calls work (Agora.io)
- [ ] ✅ AI matching works
- [ ] ✅ Document generation works
- [ ] ✅ All features functional

---

## 📊 Deployment Summary

### **Free Hosting Costs:**

| Service | Cost | Limits |
|---------|------|--------|
| **Vercel** | $0/month | Unlimited bandwidth |
| **Railway** | $0/month | 500 hours/month |
| **Database** | $0/month | 512MB storage |
| **Domain** | ~$12/year | Optional |
| **TOTAL** | **$0-1/month** | Perfect for MVP! |

---

## 🚀 Quick Start Commands

### **Complete Deployment in 30 Minutes:**

```powershell
# 1. Clean up
cd "D:\All Project\Nyay Path"
# Manually delete nyaypath-frontend folder

# 2. Initialize Git
git init
git add .
git commit -m "Initial commit"

# 3. Push to GitHub
git remote add origin https://github.com/YOUR_USERNAME/dhaara-ai.git
git push -u origin main

# 4. Deploy Backend (Railway)
# - Go to railway.app
# - Connect GitHub
# - Deploy dhaaraai-backend
# - Add PostgreSQL
# - Copy backend URL

# 5. Deploy Frontend (Vercel)
# - Go to vercel.com
# - Import from GitHub
# - Set root: dhaaraai-frontend
# - Add env vars
# - Deploy
# - Done!
```

---

## 🎊 Congratulations!

Your Dhaara AI platform is now live and accessible worldwide! 🌍

**Share your app:**
- Frontend: `https://your-app.vercel.app`
- Users can access from anywhere
- All features working
- **100% Free!**

---

**Deployment Date:** Ready to deploy now!  
**Total Cost:** $0/month  
**Time Required:** 30-60 minutes  
**Difficulty:** Easy (following this guide)  

## 🚀 START DEPLOYING NOW!

Follow the steps above and your app will be live in under an hour!

