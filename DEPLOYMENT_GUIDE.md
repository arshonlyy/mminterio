# MM Interio - Deployment Guide

## Prerequisites
- Java 17+ installed on your server
- Maven installed on your server (or build locally)
- Domain: design.mminterio.in configured to point to your server IP

---

## Step 1: Build the Application

### Option A: Build on Your Local Machine
```bash
cd d:\Websites\InteriorDesign
mvn clean package -DskipTests
```

This creates: `target/mminterio-web-1.0.0.jar`

### Option B: Build on Your Server
```bash
cd /path/to/InteriorDesign
mvn clean package -DskipTests
```

---

## Step 2: Transfer Files to Server

### Using SCP (Secure Copy)
```bash
# From your local machine
scp target/mminterio-web-1.0.0.jar username@design.mminterio.in:/home/username/apps/
```

### Using SFTP
- Use FileZilla or WinSCP
- Connect to your Namecheap server
- Upload the JAR file to your home directory or preferred location

---

## Step 3: SSH into Your Server

```bash
ssh username@design.mminterio.in
```

---

## Step 4: Create Application Directory

```bash
mkdir -p /home/username/mminterio
cd /home/username/mminterio
```

---

## Step 5: Update Configuration for Production

Edit `application.properties` before building:

```properties
# Server Configuration
server.port=8080
server.servlet.context-path=/

# Application Name
spring.application.name=MM Interio

# Thymeleaf Configuration
spring.thymeleaf.cache=true

# Logging Configuration
logging.level.root=WARN
logging.level.com.mminterio=INFO

# Production Flag
spring.profiles.active=production
```

---

## Step 6: Run the Application

### Option A: Run in Foreground (Testing)
```bash
java -jar mminterio-web-1.0.0.jar
```

### Option B: Run as Background Service (Production)

#### Using nohup (Simple)
```bash
nohup java -jar mminterio-web-1.0.0.jar > mminterio.log 2>&1 &
```

#### Using Systemd Service (Recommended)

Create file: `/etc/systemd/system/mminterio.service`

```ini
[Unit]
Description=MM Interio Application
After=network.target

[Service]
Type=simple
User=username
WorkingDirectory=/home/username/mminterio
ExecStart=/usr/bin/java -jar /home/username/mminterio/mminterio-web-1.0.0.jar
Restart=always
RestartSec=10
StandardOutput=append:/home/username/mminterio/mminterio.log
StandardError=append:/home/username/mminterio/mminterio-error.log

[Install]
WantedBy=multi-user.target
```

Then run:
```bash
sudo systemctl daemon-reload
sudo systemctl enable mminterio
sudo systemctl start mminterio
sudo systemctl status mminterio
```

---

## Step 7: Configure Nginx as Reverse Proxy

If you're on a VPS, configure Nginx to handle requests:

Create file: `/etc/nginx/sites-available/mminterio`

```nginx
upstream mminterio {
    server 127.0.0.1:8080;
}

server {
    listen 80;
    server_name design.mminterio.in;

    location / {
        proxy_pass http://mminterio;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }

    # Static files caching
    location /css {
        proxy_pass http://mminterio;
        expires 30d;
        add_header Cache-Control "public, immutable";
    }

    location /js {
        proxy_pass http://mminterio;
        expires 30d;
        add_header Cache-Control "public, immutable";
    }
}
```

Enable the site:
```bash
sudo ln -s /etc/nginx/sites-available/mminterio /etc/nginx/sites-enabled/
sudo nginx -t
sudo systemctl restart nginx
```

---

## Step 8: Setup SSL Certificate (HTTPS)

### Using Let's Encrypt (Free)

```bash
sudo apt install certbot python3-certbot-nginx
sudo certbot --nginx -d design.mminterio.in
```

This will automatically configure HTTPS and redirect HTTP to HTTPS.

---

## Step 9: Verify Deployment

1. **Check if service is running:**
   ```bash
   sudo systemctl status mminterio
   ```

2. **Check logs:**
   ```bash
   tail -f /home/username/mminterio/mminterio.log
   ```

3. **Test the application:**
   ```bash
   curl http://localhost:8080
   ```

4. **Visit your domain:**
   ```
   http://design.mminterio.in
   https://design.mminterio.in
   ```

---

## Step 10: DNS Configuration in Namecheap

1. Log in to your Namecheap account
2. Go to **Domain List** → **design.mminterio.in**
3. Click **Manage** → **Advanced DNS**
4. Add/Update A Record:
   - **Name:** @
   - **Type:** A
   - **Value:** Your VPS IP Address
   - **TTL:** 3600

For subdomain `design.mminterio.in`:
   - **Name:** design
   - **Type:** A
   - **Value:** Your VPS IP Address

---

## Troubleshooting

### Application won't start
```bash
# Check Java installation
java -version

# Check port availability
sudo lsof -i :8080

# Kill process using port
sudo kill -9 <PID>
```

### Domain not resolving
```bash
# Check DNS propagation
nslookup design.mminterio.in
dig design.mminterio.in
```

### Nginx not forwarding requests
```bash
# Check Nginx configuration
sudo nginx -t

# Check Nginx logs
sudo tail -f /var/log/nginx/error.log
```

---

## Performance Optimization

### Add to JVM startup parameters:
```bash
java -Xms512m -Xmx1024m -jar mminterio-web-1.0.0.jar
```

- `-Xms`: Initial heap size
- `-Xmx`: Maximum heap size

---

## Database Setup (When Needed)

If you add a database later, update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/mminterio
spring.datasource.username=dbuser
spring.datasource.password=dbpassword
spring.jpa.hibernate.ddl-auto=update
```

---

## Backup and Maintenance

```bash
# Backup application
tar -czf mminterio-backup-$(date +%Y%m%d).tar.gz mminterio/

# Update application
# Build new JAR locally and repeat Steps 2-6

# Monitor disk space
df -h

# Check application status
sudo systemctl status mminterio
```

---

## Support

For issues, check:
1. Application logs: `/home/username/mminterio/mminterio.log`
2. Nginx logs: `/var/log/nginx/error.log`
3. System logs: `sudo journalctl -u mminterio -n 50`
