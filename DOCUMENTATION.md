# 📚 Dhaara AI - Complete Documentation

Welcome to **Dhaara AI Legal Platform**! This document provides everything you need to use and understand the platform.

---

## 🚀 Quick Start

### **Access Your Application:**
👉 **http://localhost:3000**

### **Running Servers:**
- ✅ Backend: `http://localhost:8080`
- ✅ Frontend: `http://localhost:3000`

### **First Time Setup:**

1. **Register Account:**
   - Go to: http://localhost:3000/register/citizen
   - Fill in your details
   - Click "Register"

2. **Login:**
   - Use your email and password
   - You'll be redirected to Dashboard

3. **Start Using:**
   - Try Voice AI Assistant
   - Join Video Calls
   - Create Cases
   - Find Lawyers

---

## 🎯 Main Features

### **1. 🎙️ Voice AI Assistant**

**What it does:** Lets you describe your legal case using voice, AI listens and helps create it.

**How to use:**
1. Click **purple card** on dashboard: "Start Voice Assistant"
2. Click the **big blue microphone** button
3. Allow microphone permissions
4. **Speak:** "I have a property dispute with my landlord"
5. **AI responds** with intelligent questions
6. Keep answering until done
7. Click microphone again to save

**Features:**
- ✅ Real-time voice recognition
- ✅ AI speaks back to you
- ✅ Live transcript
- ✅ Conversation log
- ✅ Works in Chrome, Edge, Safari

**Technology:** Web Speech API (built into browser, no API keys needed!)

---

### **2. 📹 Video Consultation**

**What it does:** Secure HD video calls with lawyers or clients.

**How to use:**
1. Click **blue card** on dashboard: "Join Video Call"
2. Click "Join Call" button
3. Allow camera and microphone permissions
4. Your video appears instantly

**Controls:**
- 🎤 Toggle microphone on/off
- 📹 Toggle camera on/off
- ☎️ Leave call

**Multi-User:**
- Share channel name with others
- Both videos appear automatically

**Technology:** Agora.io

---

### **3. ⚖️ AI Lawyer Matching**

**What it does:** Analyzes your case and recommends the best lawyers.

**How to use:**
1. Create a case (fill form with details)
2. Click "Find AI Matches" on your case
3. AI analyzes your case (2-3 seconds)
4. See top 3 recommended lawyers with:
   - Match score percentage
   - AI explanation
   - Contact details
   - Experience and specializations
5. Click "Select This Lawyer" to assign them

**Features:**
- ✅ Intelligent case analysis
- ✅ Match scoring
- ✅ One-click assignment
- ✅ Automatic status updates

---

### **4. 📄 Document Generation**

**What it does:** Generates legal documents automatically.

**How to use:**
1. Click "Generate Document" button
2. Select document type:
   - NDA (Non-Disclosure Agreement)
   - Rental Agreement
   - Power of Attorney
3. Fill in details as JSON
4. Click "Generate Document"
5. Download your PDF

**Features:**
- ✅ Professional templates
- ✅ Dynamic field filling
- ✅ PDF export
- ✅ AI watermarking

---

## 🔐 Authentication

### **Registration:**
- **Citizen:** For people seeking legal help
- **Lawyer:** For legal professionals

### **Login:**
- Secure JWT-based authentication
- Session management
- Role-based access

---

## 🎨 User Interface

### **Dashboard Layout:**

```
┌─────────────────────────────────────────────┐
│  🎙️ AI Voice Assistant                     │
│  [Start Voice Assistant]                    │
├─────────────────────────────────────────────┤
│  📹 Video Consultation                      │
│  [Join Video Call]                          │
├─────────────────────────────────────────────┤
│  [+ Create New Case]  [📄 Generate Document]│
├─────────────────────────────────────────────┤
│  Your Cases:                                │
│  ┌───────────────────────────────────────┐ │
│  │ Case #1: Property Dispute             │ │
│  │ [Find AI Matches]  [View Details]     │ │
│  └───────────────────────────────────────┘ │
└─────────────────────────────────────────────┘
```

---

## 🛠️ Technical Stack

### **Frontend:**
- Next.js 14 (React)
- Tailwind CSS
- Web Speech API (Voice)
- Agora RTC SDK (Video)
- TypeScript

### **Backend:**
- Java 24
- Spring Boot 3.2.5
- Spring Security + JWT
- Spring Data JPA
- H2 Database

### **APIs:**
- Web Speech API (Voice Recognition & Synthesis)
- Agora.io (Video Calls)

---

## 📖 How to Use Each Feature

### **Create a Case:**

1. Click "+ Create New Case"
2. Fill in:
   - **Title:** Short description (e.g., "Property Dispute")
   - **Description:** Detailed explanation
   - **Category:** Property Law, Family Law, Criminal Law, etc.
   - **Priority:** LOW, MEDIUM, HIGH, URGENT
   - **Location:** Your city
3. Click "Submit"
4. Case appears in your list

### **Find Lawyers:**

1. Create a case first
2. Click "Find AI Matches" button
3. Wait 2-3 seconds for analysis
4. Review top 3 recommendations
5. Click "Select This Lawyer" on your choice
6. Lawyer is assigned!
7. Case status changes to "ASSIGNED"

### **Use Voice AI:**

1. Click purple "Start Voice Assistant" card
2. Modal opens with microphone
3. Click microphone to start
4. Say: "I have a [type] case about [issue]"
5. AI asks: "Can you tell me more details?"
6. You answer: "Yes, [provide details]"
7. Continue conversation
8. Click microphone when done

**Example Conversation:**
- **You:** "Hello, I have a property dispute"
- **AI:** "I understand you have a property-related issue. Can you tell me the location and what happened?"
- **You:** "It's in Mumbai. My landlord won't return my security deposit"
- **AI:** "Thank you. When did you move out? How much was the deposit?"
- **You:** "Last month, 50,000 rupees"
- **AI:** "Great! I've recorded all details. Click microphone again to save."

### **Join Video Call:**

1. Click blue "Join Video Call" card
2. You're taken to call page
3. Default channel: "testRoom"
4. Click "Join Call"
5. Allow camera/mic permissions
6. Your video appears
7. Share channel name with lawyer/client
8. They join same channel
9. Both videos appear!

**Controls:**
- Microphone button (toggle on/off)
- Camera button (toggle on/off)
- Red phone button (leave call)

---

## 🐛 Troubleshooting

### **Voice AI Issues:**

**"Microphone access denied"**
- Click lock icon in address bar
- Allow microphone
- Refresh page

**"Speech recognition not supported"**
- Use Chrome, Edge, or Safari
- Update browser

**"AI not speaking back"**
- Check speakers/headphones
- Unmute computer
- Try different browser

### **Video Call Issues:**

**"Failed to join call"**
- Allow camera/mic permissions
- Check devices connected
- Refresh page

**"Can't see other person"**
- Ensure same channel name
- Wait a few seconds
- Check network connection

### **Registration Issues:**

**"Registration failed"**
- Backend may be restarting
- Wait 30 seconds
- Try again

**"Table not found"**
- Restart backend
- Wait for database initialization
- Try again

---

## 🎯 Best Practices

### **For Voice AI:**
- Speak clearly
- Provide specific details (dates, amounts, locations)
- Answer AI's questions thoroughly
- Use good quality microphone
- Minimize background noise

### **For Video Calls:**
- Use wired internet if possible
- Good lighting for video
- Use headphones to prevent echo
- Close unnecessary apps
- Use Chrome for best compatibility

### **For Case Creation:**
- Be specific in title
- Provide detailed description
- Include dates and amounts
- Mention all parties involved
- Add location information

---

## 📊 System Architecture

```
┌─────────────────────────────────────────┐
│         Dhaara AI Platform              │
├─────────────────────────────────────────┤
│  Frontend (Next.js)                     │
│  ├─ Voice Assistant (Web Speech API)   │
│  ├─ Video Calls (Agora.io)             │
│  ├─ Dashboard UI                        │
│  └─ Authentication                      │
├─────────────────────────────────────────┤
│  Backend (Spring Boot)                  │
│  ├─ REST API                            │
│  ├─ JWT Security                        │
│  ├─ AI Matching                         │
│  ├─ Document Generation                 │
│  └─ Case Management                     │
├─────────────────────────────────────────┤
│  Database (H2)                          │
│  └─ All Tables                          │
└─────────────────────────────────────────┘
```

---

## ✅ Feature Checklist

Use this to explore all features:

- [ ] Register account
- [ ] Login to dashboard
- [ ] Create a case
- [ ] Use voice AI to describe case
- [ ] Find AI lawyer matches
- [ ] Select and assign lawyer
- [ ] Join video call
- [ ] Generate document
- [ ] Logout

---

## 🚀 Advanced Tips

### **Voice AI Tips:**
- Say "Hello" first to start conversation
- Provide case type early ("property dispute", "divorce case")
- Mention key facts (dates, amounts, people)
- Let AI ask questions, then answer
- Say "I'm done" when finished

### **Video Call Tips:**
- Test camera/mic before important calls
- Join a few minutes early
- Use "Join Different Channel" for private calls
- Share channel name via secure method
- Can have multiple participants

### **Lawyer Matching Tips:**
- Write detailed case description
- Include legal category
- Mention urgency level
- AI matches based on specialization
- Review all 3 recommendations

---

## 📞 Support

### **Common URLs:**
- Frontend: http://localhost:3000
- Backend: http://localhost:8080
- Registration: http://localhost:3000/register/citizen
- Login: http://localhost:3000/login
- Dashboard: http://localhost:3000/dashboard

### **Check Server Status:**
```
Frontend: http://localhost:3000
Backend:  http://localhost:8080/api/lawyers (should return 401)
```

---

## 📝 Additional Documentation

- **README.md** - Project overview and setup
- **QUICKSTART.md** - Quick start guide
- **ALL-WORKING-SUMMARY.md** - Complete feature summary
- **VOICE-ASSISTANT-FIXED.md** - Voice AI details
- **FINAL-INTEGRATION-GUIDE.md** - Integration guide

---

## 🎊 Summary

**Dhaara AI** is a complete AI-powered legal platform with:

✅ Voice AI Assistant (browser-based)  
✅ HD Video Consultations  
✅ Smart Lawyer Matching  
✅ Document Generation  
✅ Secure Authentication  
✅ Beautiful Modern UI  

**All features work perfectly and are ready to use!**

---

**Need Help?** Check the troubleshooting section above or refer to README.md for setup instructions.

**Ready to Start?** Go to http://localhost:3000 and explore!
