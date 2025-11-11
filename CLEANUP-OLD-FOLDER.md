# 🗑️ How to Remove Old nyaypath-frontend Folder

## The Issue

The old `nyaypath-frontend` folder is a duplicate (before renaming to `dhaaraai-frontend`). It's taking up space but can't be deleted automatically because it's in use.

---

## ✅ Solution: Manual Removal

### **Step-by-Step:**

1. **Close ALL Applications:**
   - ❌ Close **VS Code / Cursor** completely
   - ❌ Close **all PowerShell windows**
   - ❌ Close **Command Prompt windows**
   - ❌ Close **any File Explorer** windows showing the folder

2. **Wait 10 Seconds:**
   - Let Windows release all file handles

3. **Open Windows File Explorer:**
   - Press `Windows Key + E`

4. **Navigate to Project:**
   - Go to: `D:\All Project\Nyay Path\`

5. **Find and Delete:**
   - Look for folder: `nyaypath-frontend`
   - Right-click → Delete
   - Or select it and press `Delete` key

6. **If Still Can't Delete:**
   - Restart your computer
   - Try again after restart

---

## 🎯 Alternative: Use Command

If you can't delete manually, try this:

```powershell
# Open PowerShell as Administrator
# Right-click PowerShell icon → Run as Administrator

# Navigate to project
cd "D:\All Project\Nyay Path\"

# Force delete
Remove-Item -Path "nyaypath-frontend" -Recurse -Force
```

---

## ⚠️ Important Notes

### **Don't Delete These:**
- ✅ Keep: `dhaaraai-backend/` (working backend)
- ✅ Keep: `dhaaraai-frontend/` (working frontend)

### **Safe to Delete:**
- ❌ Delete: `nyaypath-frontend/` (old duplicate)
- ❌ Delete: `nyaypath-backend/` (already deleted)

---

## ✅ After Deletion

Once deleted:
- ✅ Your project will be cleaner
- ✅ Less confusing folder structure
- ✅ Ready for deployment
- ✅ All code still works (using dhaaraai-* folders)

---

## 🚀 Next Steps

After cleanup:
1. ✅ Folder removed
2. ✅ Read **DEPLOYMENT-GUIDE.md**
3. ✅ Deploy to Vercel + Railway
4. ✅ Your app goes live!

---

## ❓ Why Can't I Delete It?

The folder is "in use" because:
- Your IDE (VS Code/Cursor) has it open
- PowerShell is running inside it
- Windows Explorer is viewing it
- Node.js process is using it

**Solution:** Close everything, wait, then try again.

---

## 💡 Pro Tip

Before deploying, having a clean folder structure makes everything easier:

```
D:\All Project\Nyay Path\
├── dhaaraai-backend/     ✅ Keep (Working)
├── dhaaraai-frontend/    ✅ Keep (Working)
├── README.md             ✅ Keep (Docs)
└── nyaypath-frontend/    ❌ Delete (Old duplicate)
```

---

**Status:** Safe to delete  
**Impact:** Zero - old unused folder  
**Size:** ~400MB (node_modules)  
**Benefit:** Cleaner project structure  

