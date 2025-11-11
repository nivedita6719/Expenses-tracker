# Error Fix Guide - ExpenseTrackerApplication

## 🔴 Error: "Cannot resolve symbol" या Red Underlines

यह error आमतौर पर तब आता है जब IntelliJ में Maven dependencies load नहीं हुई हैं।

## ✅ Solution Steps (क्रम से करें):

### Step 1: Maven Project Reload करें
1. **Right-click** करें `pom.xml` file पर (left sidebar में)
2. **Maven → Reload Project** select करें
3. Wait करें - IntelliJ dependencies download करेगा (2-5 minutes लग सकते हैं)
4. Bottom right corner में progress bar दिखेगा

### Step 2: IntelliJ Caches Clear करें
1. **File → Invalidate Caches...** menu click करें
2. **"Invalidate and Restart"** button click करें
3. IntelliJ restart होगा
4. फिर से project open करें

### Step 3: Java Version Check करें
1. **File → Project Structure** (या `Ctrl+Alt+Shift+S`)
2. **Project** tab select करें
3. **Project SDK:** Java 17 select करें (अगर नहीं है तो add करें)
4. **Project language level:** 17 select करें
4. **Apply** और **OK** click करें

### Step 4: Maven Settings Check करें
1. **File → Settings** (या `Ctrl+Alt+S`)
2. **Build, Execution, Deployment → Build Tools → Maven**
3. **Maven home path:** IntelliJ bundled Maven होना चाहिए
4. **User settings file:** Default होना चाहिए
5. **Apply** और **OK** click करें

### Step 5: Module Settings Check करें
1. **File → Project Structure → Modules**
2. `expense-tracker-api` module select करें
3. **Dependencies** tab check करें
4. सभी Spring Boot libraries दिखनी चाहिए
5. अगर नहीं दिख रही हैं, तो **Maven → Reload Project** फिर से करें

### Step 6: Enable Annotation Processing
1. **File → Settings → Build, Execution, Deployment → Compiler → Annotation Processors**
2. **Enable annotation processing** checkbox check करें
3. **Apply** और **OK** click करें

---

## 🔍 अगर अभी भी Error है:

### Check करें:
1. **Bottom status bar** में कोई error message है?
2. **Event Log** (bottom right corner) में कोई notification है?
3. **Maven Tool Window** (right sidebar) में कोई error है?

### Manual Maven Download:
1. Right sidebar में **Maven** tool window खोलें
2. `expense-tracker-api` → **Lifecycle** expand करें
3. **clean** पर double-click करें
4. फिर **install** पर double-click करें
5. Wait करें - dependencies download होंगी

---

## 📝 Quick Checklist:

- [ ] Maven Reload Project किया
- [ ] IntelliJ Caches Clear किए
- [ ] Java 17 selected है
- [ ] Annotation Processing enabled है
- [ ] Maven dependencies download हो गई हैं

---

## 💡 Alternative: File को Recreate करें

अगर कुछ भी काम नहीं कर रहा, तो:

1. `ExpenseTrackerApplication.java` file delete करें
2. नई file create करें:
   - Right-click on `com.expensetracker` package
   - **New → Java Class**
   - Name: `ExpenseTrackerApplication`
   - Kind: Class
3. नीचे दिया गया code paste करें:

```java
package com.expensetracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExpenseTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExpenseTrackerApplication.class, args);
    }
}
```

4. **Maven → Reload Project** करें

---

## ✅ Success Indicators:

जब सब ठीक हो जाएगा:
- Red underlines गायब हो जाएंगी
- `@SpringBootApplication` annotation पर hover करने पर documentation दिखेगी
- Green play button (▶) दिखेगा
- Code में कोई red marks नहीं होंगे

