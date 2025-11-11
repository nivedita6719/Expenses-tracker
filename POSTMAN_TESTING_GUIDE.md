# Postman Testing Guide - Expense Tracker API

## 📥 Postman Collection Import करने के Steps:

### Method 1: JSON File Import
1. **Postman खोलें**
2. **Import** button click करें (top left corner)
3. **"Upload Files"** tab select करें
4. `Expense_Tracker_API.postman_collection.json` file select करें
5. **Import** click करें
6. Collection left sidebar में दिखेगा: **"Expense Tracker API"**

### Method 2: Manual Import
1. Postman में **Import** click करें
2. **"Raw text"** tab select करें
3. `Expense_Tracker_API.postman_collection.json` file का content copy-paste करें
4. **Import** click करें

---

## 🚀 Testing Steps (क्रम से करें):

### Step 1: Application Run करें
- IntelliJ में application run करें
- Console में `Started ExpenseTrackerApplication` दिखना चाहिए

### Step 2: Health Check
1. **"Health Check"** request select करें
2. **Send** button click करें
3. **Expected Response (200 OK):**
   ```json
   {
     "status": "UP",
     "database": "Connected",
     "message": "MongoDB connection is healthy"
   }
   ```

### Step 3: Get All Expenses
1. **"Get All Expenses"** request select करें
2. **Send** button click करें
3. **Expected:** List of expenses (अगर data seeder ने data add किया है)

### Step 4: Add New Expenses
1. **"Add New Expense - Grocery"** request select करें
2. **Send** button click करें
3. **Expected Response (201 Created):**
   ```json
   {
     "id": "65a1b2c3d4e5f6g7h8i9j0k1",
     "title": "Grocery Shopping",
     "amount": 125.50,
     "category": "Food",
     "date": "2024-11-12"
   }
   ```
4. **Note:** Response में `id` copy करें (delete request के लिए use होगा)

### Step 5: Filter by Category
1. **"Filter by Category - Food"** request select करें
2. **Send** button click करें
3. **Expected:** सिर्फ Food category के expenses

### Step 6: Filter by Date
1. **"Filter by Date"** request select करें
2. Date change करें (अगर चाहिए)
3. **Send** button click करें
4. **Expected:** उस date के सभी expenses

### Step 7: Filter by Date Range
1. **"Filter by Date Range"** request select करें
2. `startDate` और `endDate` change करें
3. **Send** button click करें
4. **Expected:** उस range के सभी expenses

### Step 8: Get Expense by ID
1. **"Get Expense by ID"** request select करें
2. URL में `{{expense_id}}` को actual ID से replace करें
   - या Postman Variables में `expense_id` set करें
3. **Send** button click करें
4. **Expected:** Specific expense details

### Step 9: Delete Expense
1. **"Delete Expense"** request select करें
2. URL में `{{expense_id}}` को actual ID से replace करें
3. **Send** button click करें
4. **Expected Response (200 OK):** Empty body
5. फिर **"Get All Expenses"** run करें - deleted expense नहीं दिखना चाहिए

---

## 📋 Available Requests:

### 1. Health Check
- **Method:** GET
- **URL:** `http://localhost:8080/api/health`
- **Purpose:** MongoDB connection check

### 2. Get All Expenses
- **Method:** GET
- **URL:** `http://localhost:8080/api/expenses`
- **Purpose:** सभी expenses get करें (latest first)

### 3. Add New Expense (3 examples)
- **Method:** POST
- **URL:** `http://localhost:8080/api/expenses`
- **Body:** JSON with title, amount, category, date
- **Examples:**
  - Grocery Shopping (Food)
  - Uber Ride (Transportation)
  - Netflix Subscription (Entertainment)

### 4. Get Expense by ID
- **Method:** GET
- **URL:** `http://localhost:8080/api/expenses/{id}`
- **Purpose:** Specific expense get करें

### 5. Filter by Category
- **Method:** GET
- **URL:** `http://localhost:8080/api/expenses?category={category}`
- **Examples:** Food, Transportation, Entertainment

### 6. Filter by Date
- **Method:** GET
- **URL:** `http://localhost:8080/api/expenses?date=YYYY-MM-DD`
- **Format:** YYYY-MM-DD (e.g., 2024-11-12)

### 7. Filter by Date Range
- **Method:** GET
- **URL:** `http://localhost:8080/api/expenses?startDate=YYYY-MM-DD&endDate=YYYY-MM-DD`

### 8. Filter by Category and Date
- **Method:** GET
- **URL:** `http://localhost:8080/api/expenses?category={category}&date=YYYY-MM-DD`

### 9. Delete Expense
- **Method:** DELETE
- **URL:** `http://localhost:8080/api/expenses/{id}`

---

## 🧪 Sample Test Data:

### Add Expense - Food
```json
{
    "title": "Restaurant Dinner",
    "amount": 75.00,
    "category": "Food",
    "date": "2024-11-12"
}
```

### Add Expense - Health
```json
{
    "title": "Gym Membership",
    "amount": 50.00,
    "category": "Health",
    "date": "2024-11-12"
}
```

### Add Expense - Shopping
```json
{
    "title": "Online Shopping",
    "amount": 200.00,
    "category": "Shopping",
    "date": "2024-11-12"
}
```

---

## ✅ Expected Response Codes:

- **200 OK:** Successful GET, DELETE requests
- **201 Created:** Successful POST request
- **404 Not Found:** Expense ID not found
- **503 Service Unavailable:** MongoDB connection failed

---

## 💡 Tips:

1. **Variables Use करें:**
   - Collection variables में `expense_id` set करें
   - ताकि हर request में manually ID न डालनी पड़े

2. **Environment Create करें:**
   - `base_url` variable use करें
   - अगर port change करना है तो easily change हो सके

3. **Tests Add करें:**
   - Response status code check करें
   - Response body validation करें

4. **Save Responses:**
   - Important responses save करें examples के लिए

---

## 🔍 Troubleshooting:

### Error: "Connection refused"
- Application run हो रहा है या नहीं check करें
- Port 8080 available है या नहीं check करें

### Error: "404 Not Found"
- URL सही है या नहीं check करें
- Expense ID valid है या नहीं check करें

### Error: "500 Internal Server Error"
- MongoDB connection check करें
- Application logs check करें

---

## 📸 Quick Test Sequence:

1. ✅ Health Check
2. ✅ Get All Expenses
3. ✅ Add New Expense
4. ✅ Get Expense by ID (newly added)
5. ✅ Filter by Category
6. ✅ Filter by Date
7. ✅ Delete Expense
8. ✅ Get All Expenses (verify deletion)

---

**Happy Testing! 🎉**

