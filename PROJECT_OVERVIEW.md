# Expense Tracker API - Complete Project Overview

## 📋 Table of Contents
1. [Project Introduction](#project-introduction)
2. [Technology Stack](#technology-stack)
3. [Project Architecture](#project-architecture)
4. [Features & Functionality](#features--functionality)
5. [API Endpoints](#api-endpoints)
6. [Database Structure](#database-structure)
7. [How It Works](#how-it-works)
8. [Project Structure](#project-structure)
9. [Setup & Configuration](#setup--configuration)
10. [Testing](#testing)
11. [Key Components Explained](#key-components-explained)
12. [Data Flow](#data-flow)
13. [Future Enhancements](#future-enhancements)

---

## 🎯 Project Introduction

### What is Expense Tracker API?
**Expense Tracker API** is a RESTful web service built with Spring Boot and MongoDB that allows users to manage their personal expenses. It provides endpoints to create, read, update, delete, and filter expense records.

### Purpose
- Track daily expenses
- Categorize expenses (Food, Transportation, Entertainment, etc.)
- Filter expenses by category, date, or date range
- Manage expense records through REST API

### Use Cases
- Personal finance management
- Budget tracking
- Expense analysis
- Financial reporting

---

## 🛠️ Technology Stack

### Backend Framework
- **Spring Boot 3.2.0** - Java framework for building microservices
- **Java 17** - Programming language

### Database
- **MongoDB** - NoSQL document database
- **MongoDB Atlas** - Cloud-hosted MongoDB (or local MongoDB)

### Key Dependencies
- **Spring Web** - REST API support, HTTP handling
- **Spring Data MongoDB** - MongoDB integration, repository pattern
- **Lombok** - Reduces boilerplate code (getters, setters, constructors)
- **Spring Boot DevTools** - Development tools (auto-restart, live reload)

### Development Tools
- **IntelliJ IDEA** - IDE
- **Maven** - Build tool & dependency management
- **Postman** - API testing
- **MongoDB Compass** - Database GUI (optional)

---

## 🏗️ Project Architecture

### Architecture Pattern: **Layered Architecture (3-Tier)**

```
┌─────────────────────────────────────┐
│      Controller Layer (REST API)     │
│  - ExpenseController                 │
│  - HealthController                  │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│      Service Layer (Business Logic)  │
│  - ExpenseService                   │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│   Repository Layer (Data Access)     │
│  - ExpenseRepository                │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│         MongoDB Database             │
│  - expense_tracker database         │
│  - expenses collection              │
└─────────────────────────────────────┘
```

### Layer Responsibilities:

1. **Controller Layer**
   - Handles HTTP requests/responses
   - Validates input
   - Maps JSON to Java objects
   - Returns appropriate HTTP status codes

2. **Service Layer**
   - Contains business logic
   - Processes data
   - Calls repository methods
   - Handles transactions

3. **Repository Layer**
   - Database operations (CRUD)
   - Custom queries
   - Data persistence

4. **Model Layer**
   - Data structure (Expense entity)
   - MongoDB document mapping

---

## ✨ Features & Functionality

### Core Features

1. **Create Expense**
   - Add new expense with title, amount, category, date
   - Auto-generates unique ID
   - Validates input data

2. **Read Expenses**
   - Get all expenses
   - Get expense by ID
   - Get expenses sorted by date (latest first)

3. **Filter Expenses**
   - Filter by category (Food, Transportation, etc.)
   - Filter by specific date
   - Filter by date range
   - Combined filters (category + date)

4. **Delete Expense**
   - Remove expense by ID
   - Returns 404 if not found

5. **Health Check**
   - MongoDB connection status
   - API health monitoring

### Additional Features

- **Automatic Data Seeding** - Sample data on first startup
- **MongoDB Connection Verification** - Checks connection on startup
- **Comprehensive Logging** - Debug and info logs
- **Error Handling** - Proper HTTP status codes

---

## 🌐 API Endpoints

### Base URL: `http://localhost:8080/api`

### 1. Health Check
```
GET /api/health
Response: { "status": "UP", "database": "Connected" }
```

### 2. Get All Expenses
```
GET /api/expenses
Response: Array of all expenses (sorted by date, latest first)
```

### 3. Get Expense by ID
```
GET /api/expenses/{id}
Response: Single expense object or 404
```

### 4. Add New Expense
```
POST /api/expenses
Body: { "title": "...", "amount": 125.50, "category": "Food", "date": "2024-11-12" }
Response: Created expense with ID (201 Created)
```

### 5. Filter by Category
```
GET /api/expenses?category=Food
Response: Expenses matching category
```

### 6. Filter by Date
```
GET /api/expenses?date=2024-11-12
Response: Expenses on specific date
```

### 7. Filter by Date Range
```
GET /api/expenses?startDate=2024-11-01&endDate=2024-11-30
Response: Expenses within date range
```

### 8. Filter by Category and Date
```
GET /api/expenses?category=Food&date=2024-11-12
Response: Expenses matching both criteria
```

### 9. Delete Expense
```
DELETE /api/expenses/{id}
Response: 200 OK or 404 Not Found
```

---

## 💾 Database Structure

### Database: `expense_tracker`
### Collection: `expenses`

### Document Structure:
```json
{
  "_id": "65a1b2c3d4e5f6g7h8i9j0k1",  // MongoDB auto-generated
  "title": "Grocery Shopping",
  "amount": 125.50,
  "category": "Food",
  "date": "2024-11-12"
}
```

### Fields:
- **id** (String) - Unique identifier (MongoDB ObjectId)
- **title** (String) - Expense description
- **amount** (BigDecimal) - Expense amount
- **category** (String) - Expense category
- **date** (LocalDate) - Expense date (YYYY-MM-DD)

### Sample Categories:
- Food
- Transportation
- Entertainment
- Health
- Utilities
- Shopping
- Education
- Travel

---

## 🔄 How It Works

### Application Startup Flow:

1. **Spring Boot Application Starts**
   - `ExpenseTrackerApplication.main()` method runs
   - Spring Boot auto-configuration kicks in

2. **MongoDB Connection**
   - Reads `application.properties` for connection string
   - Connects to MongoDB Atlas (or local MongoDB)
   - `MongoConfig` verifies connection on startup

3. **Data Seeding** (First time only)
   - `DataSeeder` runs automatically
   - Adds 8 sample expenses if database is empty

4. **Server Starts**
   - Embedded Tomcat server starts on port 8080
   - API endpoints become available

### Request Flow (Example: Add Expense):

```
1. Client sends POST request
   POST /api/expenses
   Body: { "title": "Coffee", "amount": 5.50, ... }

2. ExpenseController receives request
   - Maps JSON to Expense object
   - Calls ExpenseService.addExpense()

3. ExpenseService processes
   - Validates data
   - Calls ExpenseRepository.save()

4. ExpenseRepository saves
   - MongoDB saves document
   - Returns saved expense with ID

5. Response sent back
   - Controller returns 201 Created
   - Response includes generated ID
```

### Request Flow (Example: Get Expenses by Category):

```
1. Client sends GET request
   GET /api/expenses?category=Food

2. ExpenseController receives
   - Extracts query parameter
   - Calls ExpenseService.getExpensesByCategory("Food")

3. ExpenseService calls
   - ExpenseRepository.findByCategory("Food")

4. Repository queries MongoDB
   - MongoDB returns matching documents

5. Response sent back
   - Controller returns 200 OK with expense list
```

---

## 📁 Project Structure

```
Expense tracker/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/expensetracker/
│   │   │       ├── ExpenseTrackerApplication.java    # Main class
│   │   │       ├── config/
│   │   │       │   ├── MongoConfig.java               # MongoDB connection verification
│   │   │       │   └── DataSeeder.java                # Sample data seeder
│   │   │       ├── controller/
│   │   │       │   ├── ExpenseController.java        # REST endpoints
│   │   │       │   └── HealthController.java         # Health check endpoint
│   │   │       ├── model/
│   │   │       │   └── Expense.java                  # Expense entity
│   │   │       ├── repository/
│   │   │       │   └── ExpenseRepository.java         # Database operations
│   │   │       └── service/
│   │   │           └── ExpenseService.java           # Business logic
│   │   └── resources/
│   │       └── application.properties                # Configuration
│   └── test/                                          # Test files (future)
├── pom.xml                                           # Maven dependencies
├── .gitignore                                        # Git ignore rules
├── README.md                                         # Project documentation
├── Expense_Tracker_API.postman_collection.json     # Postman collection
└── PROJECT_OVERVIEW.md                              # This file
```

---

## ⚙️ Setup & Configuration

### Prerequisites:
- Java 17 or higher
- Maven 3.6+ (or IntelliJ bundled Maven)
- MongoDB Atlas account (or local MongoDB)

### Configuration File: `application.properties`

```properties
# Server
server.port=8080

# MongoDB Atlas Connection
spring.data.mongodb.uri=mongodb+srv://username:password@cluster.mongodb.net/expense_tracker
spring.data.mongodb.database=expense_tracker

# Application
spring.application.name=expense-tracker-api

# Logging
logging.level.org.springframework.data.mongodb.core.MongoTemplate=DEBUG
```

### MongoDB Setup:
1. Create MongoDB Atlas account
2. Create cluster (free tier available)
3. Create database user
4. Whitelist IP address (0.0.0.0/0 for development)
5. Get connection string
6. Update `application.properties`

---

## 🧪 Testing

### Manual Testing:
- **Postman Collection** - 13 pre-configured requests
- **Browser** - GET requests can be tested directly
- **MongoDB Compass** - Verify data in database

### Test Scenarios:
1. ✅ Health check
2. ✅ Add expense
3. ✅ Get all expenses
4. ✅ Get expense by ID
5. ✅ Filter by category
6. ✅ Filter by date
7. ✅ Filter by date range
8. ✅ Delete expense
9. ✅ Error handling (404, etc.)

### Sample Test Data:
- Grocery Shopping (Food) - $125.50
- Uber Ride (Transportation) - $25.00
- Netflix Subscription (Entertainment) - $15.99
- Gym Membership (Health) - $50.00

---

## 🔧 Key Components Explained

### 1. ExpenseTrackerApplication.java
- **Purpose:** Main entry point
- **Annotation:** `@SpringBootApplication`
- **Function:** Starts Spring Boot application

### 2. Expense.java (Model)
- **Purpose:** Data structure for expenses
- **Annotations:**
  - `@Document(collection = "expenses")` - MongoDB collection name
  - `@Id` - Primary key
  - `@Data` (Lombok) - Auto-generates getters/setters

### 3. ExpenseRepository.java
- **Purpose:** Database operations interface
- **Extends:** `MongoRepository<Expense, String>`
- **Methods:**
  - Built-in: `save()`, `findById()`, `deleteById()`, `findAll()`
  - Custom: `findByCategory()`, `findByDate()`, `findByDateBetween()`

### 4. ExpenseService.java
- **Purpose:** Business logic layer
- **Methods:**
  - `addExpense()` - Create new expense
  - `getAllExpenses()` - Get all expenses
  - `getExpensesByCategory()` - Filter by category
  - `deleteExpense()` - Remove expense

### 5. ExpenseController.java
- **Purpose:** REST API endpoints
- **Annotations:**
  - `@RestController` - REST controller
  - `@RequestMapping("/api/expenses")` - Base path
  - `@GetMapping`, `@PostMapping`, `@DeleteMapping` - HTTP methods

### 6. MongoConfig.java
- **Purpose:** MongoDB connection verification
- **Function:** Tests connection on startup, logs status

### 7. DataSeeder.java
- **Purpose:** Populate sample data
- **Trigger:** Runs on application startup (if database is empty)
- **Profile:** Only runs in non-production mode

---

## 📊 Data Flow Diagram

```
┌──────────┐
│  Client  │ (Postman/Browser)
└────┬─────┘
     │ HTTP Request
     ▼
┌─────────────────┐
│ ExpenseController│ (REST Endpoint)
└────┬────────────┘
     │ Calls
     ▼
┌─────────────────┐
│ ExpenseService  │ (Business Logic)
└────┬────────────┘
     │ Calls
     ▼
┌─────────────────┐
│ExpenseRepository│ (Data Access)
└────┬────────────┘
     │ Queries
     ▼
┌─────────────────┐
│    MongoDB      │ (Database)
└─────────────────┘
     │ Returns
     ▼
┌─────────────────┐
│  JSON Response  │
└─────────────────┘
```

---

## 🚀 Future Enhancements

### Planned Features (Day 4-5):
1. **Validation**
   - Amount > 0 validation
   - Required field validation
   - Category validation

2. **Update Endpoint (PUT)**
   - Modify existing expenses
   - Partial updates support

3. **Pagination & Sorting**
   - Page size control
   - Sort by amount, date, etc.

4. **Error Handling**
   - Global exception handler
   - Custom error messages
   - Validation error responses

### Optional Enhancements:
1. **JWT Authentication**
   - User login/signup
   - User-specific expenses
   - Secure API access

2. **Summary Endpoint**
   - Total spending per category
   - Monthly/yearly summaries
   - Statistics and analytics

3. **Frontend Integration**
   - React or Angular frontend
   - Visual expense charts
   - Interactive dashboard

4. **Advanced Features**
   - Expense categories management
   - Budget limits
   - Expense reports (PDF/Excel)
   - Email notifications

---

## 📈 Project Statistics

- **Total Files:** ~15 Java files
- **API Endpoints:** 9 endpoints
- **Database Collections:** 1 (expenses)
- **Dependencies:** 5 main dependencies
- **Lines of Code:** ~500+ lines

---

## 🎓 Learning Outcomes

### Technologies Learned:
- Spring Boot framework
- REST API development
- MongoDB integration
- Maven build tool
- Lombok annotations
- Layered architecture pattern

### Concepts Learned:
- RESTful API design
- CRUD operations
- Database queries
- Dependency injection
- Repository pattern
- Service layer pattern

---

## 📝 Summary

**Expense Tracker API** is a complete RESTful web service that demonstrates:
- ✅ Spring Boot application development
- ✅ MongoDB database integration
- ✅ REST API design and implementation
- ✅ Layered architecture pattern
- ✅ CRUD operations
- ✅ Data filtering and querying
- ✅ Error handling
- ✅ API documentation

This project serves as a foundation for building more complex applications and can be extended with authentication, frontend, and advanced features.

---

## 🔗 Quick Links

- **API Base URL:** `http://localhost:8080/api`
- **Health Check:** `http://localhost:8080/api/health`
- **All Expenses:** `http://localhost:8080/api/expenses`
- **Postman Collection:** `Expense_Tracker_API.postman_collection.json`
- **Documentation:** `README.md`

---

**Project Status:** ✅ Complete (Day 2 & 3)
**Next Steps:** Day 4 - Validation & Advanced Features

