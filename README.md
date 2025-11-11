# Expense Tracker API

A RESTful API for managing expenses built with Spring Boot and MongoDB.

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MongoDB (local installation or MongoDB Atlas account)

## MongoDB Setup

### Option 1: Local MongoDB Installation

1. **Install MongoDB locally:**
   - Windows: Download from [MongoDB Download Center](https://www.mongodb.com/try/download/community)
   - Or use Chocolatey: `choco install mongodb`
   - Or use Docker: `docker run -d -p 27017:27017 --name mongodb mongo:latest`

2. **Start MongoDB service:**
   - Windows: MongoDB should start automatically as a service
   - Or manually: `mongod --dbpath <your-data-path>`

3. **Verify MongoDB is running:**
   ```bash
   mongosh
   # or
   mongo
   ```

### Option 2: MongoDB Atlas (Cloud)

1. **Create a free cluster:**
   - Go to [MongoDB Atlas](https://www.mongodb.com/cloud/atlas)
   - Sign up for a free account
   - Create a new cluster (free tier: M0)

2. **Configure database access:**
   - Go to "Database Access" → Create a database user
   - Note your username and password

3. **Configure network access:**
   - Go to "Network Access" → Add IP Address
   - Add `0.0.0.0/0` for development (or your specific IP)

4. **Get connection string:**
   - Go to "Database" → Click "Connect" → Choose "Connect your application"
   - Copy the connection string

5. **Update `application.properties`:**
   ```properties
   spring.data.mongodb.uri=mongodb+srv://<username>:<password>@<cluster-url>/expense_tracker?retryWrites=true&w=majority
   ```
   Replace `<username>`, `<password>`, and `<cluster-url>` with your actual values.

## Project Setup

1. **Clone or navigate to the project directory:**
   ```bash
   cd "Expense tracker"
   ```

2. **Build the project:**
   ```bash
   mvn clean install
   ```

3. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```
   Or run the `ExpenseTrackerApplication` class from your IDE.

## Testing MongoDB Connection

Once the application is running:

1. **Check application logs:**
   - Look for: `"✓ MongoDB connection verified successfully!"`
   - If you see connection errors, verify your MongoDB URI in `application.properties`

2. **Test via Health Endpoint:**
   ```bash
   curl http://localhost:8080/api/health
   ```
   Or open in browser: `http://localhost:8080/api/health`

   Expected response:
   ```json
   {
     "status": "UP",
     "database": "Connected",
     "message": "MongoDB connection is healthy"
   }
   ```

## Project Structure

```
expense-tracker-api/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/expensetracker/
│   │   │       ├── ExpenseTrackerApplication.java
│   │   │       ├── config/
│   │   │       │   ├── MongoConfig.java
│   │   │       │   └── DataSeeder.java
│   │   │       ├── controller/
│   │   │       │   ├── HealthController.java
│   │   │       │   └── ExpenseController.java
│   │   │       ├── model/
│   │   │       │   └── Expense.java
│   │   │       ├── repository/
│   │   │       │   └── ExpenseRepository.java
│   │   │       └── service/
│   │   │           └── ExpenseService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## Configuration

### application.properties

- `server.port`: Server port (default: 8080)
- `spring.data.mongodb.uri`: MongoDB connection URI
- `spring.data.mongodb.database`: Database name (default: expense_tracker)

## Dependencies

- **Spring Boot 3.2.0**: Core framework
- **Spring Web**: REST API support
- **Spring Data MongoDB**: MongoDB integration
- **Lombok**: Reduces boilerplate code
- **Spring Boot DevTools**: Development tools (auto-restart, etc.)

## API Endpoints

### Health Check

**GET** `/api/health`
- Check MongoDB connection status
- **Response 200:**
  ```json
  {
    "status": "UP",
    "database": "Connected",
    "message": "MongoDB connection is healthy"
  }
  ```

### Expense Endpoints

#### 1. Add New Expense

**POST** `/api/expenses`
- Create a new expense
- **Request Body:**
  ```json
  {
    "title": "Grocery Shopping",
    "amount": 125.50,
    "category": "Food",
    "date": "2024-01-15"
  }
  ```
- **Response 201:**
  ```json
  {
    "id": "65a1b2c3d4e5f6g7h8i9j0k1",
    "title": "Grocery Shopping",
    "amount": 125.50,
    "category": "Food",
    "date": "2024-01-15"
  }
  ```

#### 2. Get All Expenses

**GET** `/api/expenses`
- Retrieve all expenses (ordered by date, latest first)
- **Response 200:**
  ```json
  [
    {
      "id": "65a1b2c3d4e5f6g7h8i9j0k1",
      "title": "Netflix Subscription",
      "amount": 15.99,
      "category": "Entertainment",
      "date": "2024-01-20"
    },
    {
      "id": "65a1b2c3d4e5f6g7h8i9j0k2",
      "title": "Uber Ride",
      "amount": 25.00,
      "category": "Transportation",
      "date": "2024-01-19"
    }
  ]
  ```

#### 3. Get Expense by ID

**GET** `/api/expenses/{id}`
- Retrieve a specific expense by ID
- **Response 200:** Expense object
- **Response 404:** Not found

#### 4. Filter Expenses by Category

**GET** `/api/expenses?category=Food`
- Get all expenses in a specific category
- **Query Parameters:**
  - `category` (optional): Filter by category name
- **Example:** `GET /api/expenses?category=Food`

#### 5. Filter Expenses by Date

**GET** `/api/expenses?date=2024-01-15`
- Get all expenses on a specific date
- **Query Parameters:**
  - `date` (optional): Filter by date (format: YYYY-MM-DD)
- **Example:** `GET /api/expenses?date=2024-01-15`

#### 6. Filter Expenses by Date Range

**GET** `/api/expenses?startDate=2024-01-01&endDate=2024-01-31`
- Get all expenses within a date range
- **Query Parameters:**
  - `startDate` (optional): Start date (format: YYYY-MM-DD)
  - `endDate` (optional): End date (format: YYYY-MM-DD)
- **Example:** `GET /api/expenses?startDate=2024-01-01&endDate=2024-01-31`

#### 7. Filter by Category and Date

**GET** `/api/expenses?category=Food&date=2024-01-15`
- Get expenses matching both category and date
- **Example:** `GET /api/expenses?category=Food&date=2024-01-15`

#### 8. Delete Expense

**DELETE** `/api/expenses/{id}`
- Delete an expense by ID
- **Response 200:** Success
- **Response 404:** Expense not found

## Sample Data

The application automatically seeds sample expenses on first startup (in non-production mode). Sample categories include:
- Food
- Transportation
- Entertainment
- Health

You can verify the data in MongoDB Compass or by calling `GET /api/expenses`.

## Testing with Postman

### Import Collection

1. Create a new Postman collection named "Expense Tracker API"
2. Add the following requests:

**Add Expense:**
- Method: POST
- URL: `http://localhost:8080/api/expenses`
- Headers: `Content-Type: application/json`
- Body (raw JSON):
  ```json
  {
    "title": "Coffee Shop",
    "amount": 8.50,
    "category": "Food",
    "date": "2024-01-20"
  }
  ```

**Get All Expenses:**
- Method: GET
- URL: `http://localhost:8080/api/expenses`

**Get Expenses by Category:**
- Method: GET
- URL: `http://localhost:8080/api/expenses?category=Food`

**Get Expenses by Date:**
- Method: GET
- URL: `http://localhost:8080/api/expenses?date=2024-01-20`

**Delete Expense:**
- Method: DELETE
- URL: `http://localhost:8080/api/expenses/{id}` (replace {id} with actual expense ID)

## Data Model

### Expense Entity

```java
{
  "id": String (auto-generated),
  "title": String (required),
  "amount": BigDecimal (required),
  "category": String (required),
  "date": LocalDate (required, format: YYYY-MM-DD)
}
```

### Example Categories

- Food
- Transportation
- Entertainment
- Health
- Utilities
- Shopping
- Education
- Travel

## Troubleshooting

### Connection Issues

- **"Connection refused"**: Ensure MongoDB is running locally
- **"Authentication failed"**: Check username/password in MongoDB Atlas connection string
- **"Network timeout"**: Verify network access settings in MongoDB Atlas
- **"Database not found"**: Database will be created automatically on first use

### Port Already in Use

If port 8080 is already in use, change it in `application.properties`:
```properties
server.port=8081
```

## License

This project is for educational purposes.

