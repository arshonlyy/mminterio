# MM Interio - cPanel Shared Hosting Deployment Guide

## ⚠️ Important: Shared Hosting Limitations

**Standard cPanel shared hosting typically does NOT support Java applications** for several reasons:
- No Java runtime environment installed
- Cannot run background Java processes
- Memory and process restrictions
- Limited command-line access
- No root/sudo permissions needed for Java setup

---

## Your Options for cPanel Shared Hosting:

### Option 1: Use External Java Hosting (RECOMMENDED)
Deploy your Spring Boot app to a platform that supports Java, then point your domain there.

**Best Platforms:**
1. **Heroku** (Free tier available, easy deployment)
2. **AWS Elastic Beanstalk**
3. **Google Cloud Run**
4. **Azure App Service**
5. **Railway.app**
6. **Render.com**

**Steps:**
1. Deploy app to cloud platform
2. In cPanel, update DNS to point to cloud platform
3. Set up custom domain routing

---

### Option 2: Check with Namecheap Support
Contact Namecheap support to ask:
- "Does my cPanel hosting support Java applications?"
- "Can I install and run Tomcat?"
- "Do you offer any Java hosting plans?"

---

### Option 3: Upgrade to VPS Hosting
Namecheap offers VPS hosting which DOES support Java. This would allow full deployment as outlined in the deployment guide.

**Namecheap VPS Advantages:**
- Full root access
- Can install Java, Maven, Nginx
- Can run background services
- Better performance
- Usually $5-20/month

---

## EASIEST SOLUTION: Deploy to Heroku (FREE)

### Step 1: Create Heroku Account
1. Go to https://www.heroku.com
2. Sign up (free account available)
3. Install Heroku CLI

### Step 2: Create Procfile

Create file in project root: `Procfile`

```
web: java -Xmx300m -Xms75m -jar target/mminterio-web-*.jar --server.port=$PORT
```

### Step 3: Create application.properties for Heroku

File: `src/main/resources/application-heroku.properties`

```properties
server.port=${PORT:8080}
server.servlet.context-path=/
spring.thymeleaf.cache=true
logging.level.root=WARN
logging.level.com.mminterio=INFO
```

### Step 4: Update pom.xml (Add build plugin)

Add this in the `<build>` section:

```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-shade-plugin</artifactId>
    <version>3.2.4</version>
    <executions>
        <execution>
            <phase>package</phase>
            <goals>
                <goal>shade</goal>
            </goals>
        </execution>
    </executions>
</plugin>
```

### Step 5: Build Application

```bash
cd d:\Websites\InteriorDesign
mvn clean package -DskipTests
```

### Step 6: Deploy to Heroku

```bash
# Login to Heroku
heroku login

# Create app
heroku create design-mminterio

# Deploy
git push heroku main
# or if not using git:
heroku deploy:jar target/mminterio-web-1.0.0.jar --app design-mminterio

# View logs
heroku logs --tail --app design-mminterio
```

### Step 7: Point Domain to Heroku

In **Namecheap cPanel**:

1. Go to **Zone Editor** or **Advanced DNS**
2. Update records:
   - For `design.mminterio.in`, add CNAME record pointing to Heroku
   - Or use Heroku's custom domain feature

**In Heroku Dashboard:**
1. Go to app settings
2. Add domain: `design.mminterio.in`
3. Heroku will give you DNS instructions

---

## ALTERNATIVE: Deploy to Railway.app (SIMPLER THAN HEROKU)

### Step 1: Connect GitHub
1. Push your code to GitHub
2. Go to https://railway.app
3. Sign up with GitHub
4. Connect your repository

### Step 2: Add Procfile
```
web: java -jar target/mminterio-web-*.jar
```

### Step 3: Deploy
Railway automatically detects Maven project and builds it.

### Step 4: Connect Domain
Railway provides easy domain connection instructions.

---

## CONVERT TO NODE.js (IF JAVA NOT AVAILABLE)

If you absolutely must use cPanel shared hosting without upgrading:

1. Rewrite the application in Node.js/Express (similar functionality)
2. Deploy to shared hosting using cPanel's Node.js support

This would require significant code rewrite, so **NOT recommended** unless necessary.

---

## RECOMMENDED PATH FORWARD:

### For Quick Launch (1-2 hours):
1. ✅ Deploy to Railway.app or Heroku
2. ✅ Point your domain there
3. ✅ Website live immediately

### For Production (Best):
1. ✅ Upgrade Namecheap to VPS (~$5-20/month extra)
2. ✅ Follow full deployment guide on VPS
3. ✅ Better performance, more control, better security

---

## Quick Start: Deploy to Railway.app NOW

```bash
# 1. Install Railway CLI
npm install -g @railway/cli

# 2. Login
railway login

# 3. Navigate to project
cd d:\Websites\InteriorDesign

# 4. Initialize Railway project
railway init

# 5. Create Procfile
echo "web: java -jar target/mminterio-web-*.jar" > Procfile

# 6. Build
mvn clean package -DskipTests

# 7. Deploy
railway deploy

# 8. View live URL
railway status
```

---

## Need Help Choosing?

**Choose HEROKU/RAILWAY if:**
- You want quick deployment
- You don't want to manage servers
- You need auto-scaling
- You're starting small

**Choose VPS if:**
- You want full control
- You expect high traffic
- You want lower long-term costs
- You need advanced configuration

---

Would you like me to help you with:
1. **Deploy to Railway.app** (easiest, fastest)
2. **Deploy to Heroku** (more popular, free tier)
3. **Upgrade to Namecheap VPS** (best for production)

Let me know which option you prefer!
