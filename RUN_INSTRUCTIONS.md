# Application Run करने के लिए Instructions (Hindi/English)

## IntelliJ IDEA में Run करने के Steps:

### Method 1: IntelliJ में Direct Run
1. **Project को Open करें** - IntelliJ में "Expense tracker" project open होना चाहिए
2. **ExpenseTrackerApplication.java** file को open करें
3. **Right-click** करें `ExpenseTrackerApplication` class पर
4. **"Run 'ExpenseTrackerApplication.main()'"** select करें
   - या **Green Play Button (▶)** click करें class के बगल में
   - या **Shift + F10** press करें

### Method 2: Terminal/Command Line से Run
1. **Terminal खोलें** (IntelliJ में bottom panel में Terminal tab)
2. **Maven command run करें:**
   ```bash
   mvn spring-boot:run
   ```

### Method 3: Maven से Build करके Run
```bash
# पहले build करें
mvn clean install

# फिर run करें
mvn spring-boot:run
```

## Common Issues और Solutions:

### Issue 1: Java Version Problem
**Error:** "Java version mismatch" या "Unsupported class file version"

**Solution:**
- IntelliJ में: **File → Project Structure → Project**
- **Project SDK:** Java 17 select करें
- **Project language level:** 17 select करें

### Issue 2: Maven Dependencies Download नहीं हो रहे
**Solution:**
```bash
# Terminal में run करें:
mvn clean install -U
```

### Issue 3: MongoDB Connection Error
**Error:** "Connection refused" या "Authentication failed"

**Solution:**
1. `application.properties` file check करें
2. MongoDB Atlas में:
   - **Network Access** में अपना IP address add करें (0.0.0.0/0 for all)
   - Database user का password सही है या नहीं check करें

### Issue 4: Port 8080 Already in Use
**Error:** "Port 8080 is already in use"

**Solution:**
- `application.properties` में port change करें:
  ```properties
  server.port=8081
  ```

## Success Indicators (काम कर रहा है या नहीं):

✅ **Application successfully run होने पर:**
- Console में दिखेगा: `"Started ExpenseTrackerApplication"`
- Console में दिखेगा: `"✓ MongoDB connection verified successfully!"`
- Browser में open करें: `http://localhost:8080/api/health`

## Test करने के लिए:

1. **Health Check:**
   - Browser में: `http://localhost:8080/api/health`
   - या Postman में: GET `http://localhost:8080/api/health`

2. **Get All Expenses:**
   - Browser में: `http://localhost:8080/api/expenses`
   - या Postman में: GET `http://localhost:8080/api/expenses`

## अगर अभी भी Problem है:

1. **IntelliJ को Restart करें**
2. **Maven Reload करें:**
   - Right-click on `pom.xml` → **Maven → Reload Project**
3. **Invalidate Caches:**
   - **File → Invalidate Caches → Invalidate and Restart**

