# Expense Tracker API - Quick Summary

## 🎯 What is This Project?

**Expense Tracker API** = RESTful web service to manage personal expenses

- Built with: **Spring Boot + MongoDB**
- Purpose: Track, filter, and manage expenses
- Type: Backend API (no frontend yet)

---

## 🏗️ Architecture (3 Layers)

```
Controller (REST API)
    ↓
Service (Business Logic)
    ↓
Repository (Database)
    ↓
MongoDB
```

---

## ✨ Main Features

1. ✅ **Add Expense** - Create new expense records
2. ✅ **Get All Expenses** - View all expenses
3. ✅ **Get by ID** - View specific expense
4. ✅ **Filter by Category** - Food, Transportation, etc.
5. ✅ **Filter by Date** - Specific date or date range
6. ✅ **Delete Expense** - Remove expense by ID
7. ✅ **Health Check** - MongoDB connection status

---

## 🌐 API Endpoints (9 Total)

| Method | Endpoint | Purpose |
|--------|----------|---------|
| GET | `/api/health` | Health check |
| GET | `/api/expenses` | Get all expenses |
| GET | `/api/expenses/{id}` | Get by ID |
| POST | `/api/expenses` | Add new expense |
| GET | `/api/expenses?category=X` | Filter by category |
| GET | `/api/expenses?date=YYYY-MM-DD` | Filter by date |
| GET | `/api/expenses?startDate=X&endDate=Y` | Date range filter |
| DELETE | `/api/expenses/{id}` | Delete expense |

---

## 💾 Database

- **Database:** `expense_tracker`
- **Collection:** `expenses`
- **Fields:** id, title, amount, category, date
- **Storage:** MongoDB Atlas (cloud) or local MongoDB

---

## 📁 Project Structure

```
com.expensetracker/
├── ExpenseTrackerApplication.java  (Main class)
├── controller/  (REST endpoints)
├── service/     (Business logic)
├── repository/  (Database operations)
├── model/       (Expense entity)
└── config/      (MongoDB config, Data seeder)
```

---

## 🛠️ Technology Stack

- **Framework:** Spring Boot 3.2.0
- **Language:** Java 17
- **Database:** MongoDB
- **Build Tool:** Maven
- **Libraries:** Lombok, Spring Web, Spring Data MongoDB

---

## 🔄 How It Works

1. **Start Application** → Connects to MongoDB
2. **Client sends request** → POST /api/expenses
3. **Controller receives** → Maps JSON to Java object
4. **Service processes** → Business logic
5. **Repository saves** → MongoDB stores data
6. **Response sent** → JSON with created expense

---

## 📊 Sample Data Structure

```json
{
  "id": "65a1b2c3d4e5f6g7h8i9j0k1",
  "title": "Grocery Shopping",
  "amount": 125.50,
  "category": "Food",
  "date": "2024-11-12"
}
```

---

## 🧪 Testing

- **Postman Collection:** 13 pre-configured requests
- **Health Check:** Verify MongoDB connection
- **All CRUD operations:** Tested and working
- **Filters:** Category, date, date range

---

## 🚀 Key Highlights

✅ **Clean Architecture** - Well-organized layers
✅ **RESTful Design** - Standard HTTP methods
✅ **MongoDB Integration** - Cloud database
✅ **Comprehensive API** - 9 endpoints
✅ **Ready to Test** - Postman collection included
✅ **Auto Data Seeding** - Sample data on startup

---

## 📈 Project Stats

- **Files:** ~15 Java files
- **Endpoints:** 9
- **Dependencies:** 5 main
- **Lines of Code:** 500+

---

## 🔮 Future Enhancements

- Validation (amount > 0, required fields)
- Update endpoint (PUT)
- Pagination & sorting
- JWT authentication
- Summary endpoint (category totals)
- Frontend (React/Angular)

---

## 💡 Key Learning Points

1. **Spring Boot** - Framework for microservices
2. **REST API** - HTTP-based API design
3. **MongoDB** - NoSQL document database
4. **Layered Architecture** - Separation of concerns
5. **Repository Pattern** - Database abstraction

---

## 🎯 Use Cases

- Personal finance tracking
- Budget management
- Expense analysis
- Financial reporting
- Category-wise spending analysis

---

**Status:** ✅ Complete (Day 2 & 3)
**Next:** Day 4 - Validation & Advanced Features

