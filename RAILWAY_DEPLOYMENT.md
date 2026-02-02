# Railway.app Deployment - Step-by-Step Guide

## ✅ Your Project is Ready for Deployment!

JAR File Location: `D:\Websites\InteriorDesign\target\mminterio-web-1.0.0.jar`

---

## Step 1: Initialize Git Repository (If Not Already Done)

```bash
cd d:\Websites\InteriorDesign

# Initialize git
git init

# Add all files
git add .

# Create initial commit
git commit -m "Initial commit - MM Interio Website"
```

---

## Step 2: Create GitHub Repository

1. Go to https://github.com/new
2. Create new repository: `mm-interio-website`
3. Make it Public
4. Don't initialize with README (we already have one)

Then push your code:

```bash
git remote add origin https://github.com/YOUR_USERNAME/mm-interio-website.git
git branch -M main
git push -u origin main
```

---

## Step 3: Deploy to Railway.app

### Option A: Using Railway Dashboard (EASIEST)

1. **Go to https://railway.app**
2. **Sign in** (or create account with GitHub)
3. Click **+ New Project**
4. Select **Deploy from GitHub Repo**
5. Authorize Railway to access your GitHub
6. Select your repository: `mm-interio-website`
7. Click **Deploy**

Railway will automatically:
- Detect it's a Maven project
- Build the JAR file
- Deploy the application
- Give you a live URL

**Your app will be live in 2-3 minutes!**

### Option B: Using Railway CLI

```bash
# 1. Install Railway
# Download from https://railway.app/dashboard
# Or use: npm install -g @railway/cli

# 2. Login
railway login

# 3. Navigate to project
cd d:\Websites\InteriorDesign

# 4. Create new project
railway init

# 5. Deploy
railway up

# 6. Get URL
railway status
```

---

## Step 4: Connect Your Domain (design.mminterio.in)

### In Railway Dashboard:

1. Go to your project
2. Click **Settings** → **Domains**
3. Click **Add Domain**
4. Enter: `design.mminterio.in`
5. Railway will show you DNS instructions

### In Namecheap:

1. Log in to Namecheap
2. Go to **Domain List** → **design.mminterio.in**
3. Click **Manage**
4. Go to **Advanced DNS**
5. Add CNAME record:
   - **Type:** CNAME
   - **Name:** design
   - **Value:** [Railway will provide this]
   - **TTL:** 3600

**OR** if Railway provides an IP address:
   - **Type:** A
   - **Name:** @
   - **Value:** [Railway IP]
   - **TTL:** 3600

---

## Step 5: Verify Deployment

Wait 5-10 minutes for DNS to propagate, then visit:

```
https://design.mminterio.in
```

✅ Your website is LIVE!

---

## Step 6: Monitor Your Application

### View Logs:
1. Go to Railway Dashboard
2. Select your project
3. Click **Logs** tab
4. Watch real-time logs

### Check Status:
- Railway shows memory usage
- Shows if app is running/crashed
- Shows deployment history

---

## Environment Variables (Optional)

If you need to add environment-specific settings:

1. In Railway Dashboard → **Variables**
2. Add any custom variables needed
3. Your app will restart automatically

Example:
```
SPRING_PROFILES_ACTIVE=production
```

---

## Automatic Deploys

Railway will automatically redeploy whenever you:
1. Push code to your GitHub main branch
2. Or manually trigger redeploy from Dashboard

---

## Troubleshooting

### App Not Starting?
1. Check **Logs** in Railway Dashboard
2. Look for error messages
3. Common issues:
   - Port binding error (Railway sets PORT automatically - we handle this)
   - Missing dependencies (run `mvn clean package` locally first)

### Domain Not Working?
1. Check DNS propagation: https://dnschecker.org
2. Verify CNAME record in Namecheap is correct
3. Wait 10-15 minutes for full propagation
4. Clear browser cache (Ctrl+Shift+Delete)

### Performance Issues?
1. Railway auto-scales as needed
2. Check memory usage in Dashboard
3. Basic tier is usually sufficient for starting

---

## Costs

**Free Plan Includes:**
- Deploy as many apps as you want
- 5GB of egress per month (outgoing data)
- Shared postgres database (500 MB)
- Sufficient for starting

**When You Grow:**
- Pay only for what you use
- Scale automatically
- Typical cost: $5-20/month

---

## Next Steps After Deployment

1. **Test all pages:**
   - Home page ✓
   - About Us ✓
   - Services ✓
   - Blogs ✓
   - Contact Form ✓

2. **Monitor logs for any issues**

3. **Set up automatic SSL/TLS:**
   - Railway handles this automatically
   - Your site has HTTPS by default

4. **Later enhancements:**
   - Add database (PostgreSQL, MySQL)
   - Set up email for contact forms
   - Add analytics
   - Set up CDN for static files

---

## Quick Summary

| Step | Time | What to Do |
|------|------|-----------|
| 1 | 5 min | Push code to GitHub |
| 2 | 10 min | Connect Railway to GitHub |
| 3 | 2-3 min | Railway auto-deploys |
| 4 | 5 min | Add CNAME record to Namecheap |
| 5 | 10 min | Wait for DNS propagation |
| 6 | 1 min | Visit your live site! |

**Total Time: ~30 minutes** ⏱️

---

## Support & Documentation

- Railway Docs: https://docs.railway.app
- GitHub: https://github.com (for code hosting)
- Namecheap Support: https://namecheap.com/support

---

## Keep Your Local Copy Updated

After deploying, you can still:
- Make changes locally
- Test on localhost:8080
- Commit and push to GitHub
- Railway automatically redeploys

```bash
# Make changes
git add .
git commit -m "Update content"
git push origin main

# Railway auto-deploys!
# Check at https://design.mminterio.in
```

---

**You're all set! 🚀 Your MM Interio website is ready for the world!**
