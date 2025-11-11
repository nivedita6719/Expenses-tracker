# IntelliJ में Application Run करने का Step-by-Step Guide

## ⚠️ Maven Command Line Install नहीं है? कोई बात नहीं!
IntelliJ में built-in Maven होता है, इसलिए command line की जरूरत नहीं है।

## 🚀 Method 1: IntelliJ में Direct Run (सबसे आसान)

### Step 1: ExpenseTrackerApplication.java file open करें
- Left sidebar में `src/main/java/com/expensetracker/ExpenseTrackerApplication.java` file पर double-click करें

### Step 2: Run Button दबाएं
- File open होने के बाद, आपको line 9 पर `public static void main(String[] args) {` के बगल में **green play button (▶)** दिखेगा
- उस **green play button** पर click करें
- या **class name** (`ExpenseTrackerApplication`) के बगल में भी green play button होगा

### Step 3: "Run 'ExpenseTrackerApplication'" select करें
- Dropdown menu में "Run 'ExpenseTrackerApplication'" select करें

### Step 4: Wait करें
- IntelliJ automatically Maven dependencies download करेगा (पहली बार में थोड़ा time लग सकता है)
- Console में logs दिखेंगे

---

## 🔧 Method 2: IntelliJ के Maven Tool Window से Run

### Step 1: Maven Tool Window खोलें
- Right sidebar में **"Maven"** tab click करें
- या **View → Tool Windows → Maven** menu से

### Step 2: Maven Lifecycle में spring-boot:run find करें
- `expense-tracker-api` project expand करें
- `Plugins` → `spring-boot` → `spring-boot:run` पर double-click करें

---

## 🎯 Method 3: Run Configuration बनाएं

### Step 1: Run Configuration create करें
1. Top menu में **Run → Edit Configurations...** click करें
2. **"+"** button click करें
3. **"Spring Boot"** select करें

### Step 2: Configuration fill करें
- **Name:** ExpenseTrackerApplication
- **Main class:** `com.expensetracker.ExpenseTrackerApplication` (browse button से select करें)
- **Use classpath of module:** `expense-tracker-api` select करें

### Step 3: Apply और Run करें
- **Apply** click करें
- **OK** click करें
- Top right corner में run dropdown से **"ExpenseTrackerApplication"** select करें और play button दबाएं

---

## ✅ Success Check

Application successfully run होने पर console में ये दिखेगा:

```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.2.0)

... (logs)
✓ MongoDB connection verified successfully!
✓ Connected to database: expense_tracker
Started ExpenseTrackerApplication in X.XXX seconds
```

---

## 🧪 Test करें

Application run होने के बाद:

1. **Browser में open करें:**
   - `http://localhost:8080/api/health`
   - या `http://localhost:8080/api/expenses`

2. **Postman में test करें:**
   - GET `http://localhost:8080/api/health`
   - GET `http://localhost:8080/api/expenses`

---

## ❌ अगर Error आ रहा है:

### Error 1: "Cannot resolve symbol" या Red underlines
**Solution:**
- Right-click on project → **Maven → Reload Project**
- **File → Invalidate Caches → Invalidate and Restart**

### Error 2: "Java version mismatch"
**Solution:**
- **File → Project Structure → Project**
- **Project SDK:** Java 17 select करें
- **Project language level:** 17 select करें

### Error 3: MongoDB Connection Error
**Solution:**
- MongoDB Atlas में अपना IP address whitelist करें
- Network Access → Add IP Address → `0.0.0.0/0` (सभी IPs)

---

## 💡 Tips:
- पहली बार run करने पर IntelliJ automatically Maven dependencies download करेगा
- Console में errors check करें
- Green play button सबसे आसान method है!

