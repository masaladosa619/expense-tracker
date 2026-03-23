# Expense Tracker with Analytics

A simple Expense Tracker application built using **Spring Boot**, **Spring JDBC**, and **PostgreSQL**.
This project helps you track your daily expenses, view analytics, and manage a budget.

---

## Tech Stack

- Java 17
- Spring Boot
- Spring JDBC (JdbcTemplate)
- PostgreSQL
- React (Frontend)

---

## Features

### CRUD Operations
- **Add Expense** — save a new expense with amount, description, date, and category
- **View All Expenses** — fetch all expenses from the database
- **Update Expense** — update an existing expense by ID
- **Delete Expense** — delete an expense by ID

### Analytics
- **Total Expense** — get the sum of all expenses using `SUM()`
- **Category-wise Spending** — see how much you spent in each category using `GROUP BY`
- **Highest Spending Category** — find which category has the most spending
- **Last 5 Transactions** — view the 5 most recent expenses using `ORDER BY date DESC LIMIT 5`
- **Top 3 Expenses** — view the 3 highest expenses using `ORDER BY amount DESC LIMIT 3`
- **Monthly Total** — see total spending per month using `EXTRACT(MONTH FROM date)`

### Budget Feature
- Set a budget value (hardcoded to 10,000)
- Compare total expenses against the budget
- Shows "Budget exceeded!" or "Within budget" message

### Category Management
- **Add Category** — add a new expense category
- **View All Categories** — list all categories

---

## Project Structure

```
expense-tracker/
├── src/main/java/com/expense/expense_tracker/
│   ├── ExpenseTrackerApplication.java    -- Main class, console output
│   ├── model/
│   │   ├── Expense.java                  -- Expense model class
│   │   └── Category.java                 -- Category model class
│   ├── DAO/
│   │   ├── ExpenseDAO.java               -- All expense database queries
│   │   └── CategoryDAO.java              -- Category database queries
│   └── controller/
│       ├── ExpenseController.java        -- REST API for expenses
│       └── CategoryController.java       -- REST API for categories
├── src/main/resources/
│   └── application.properties            -- Database config
└── frontend/                             -- React frontend
```

---

## REST API Endpoints

### Expense Endpoints

| Method   | URL                          | Description                  |
|----------|------------------------------|------------------------------|
| GET      | `/expenses`                  | Get all expenses             |
| POST     | `/expenses/add`              | Add a new expense            |
| PUT      | `/expenses/update`           | Update an expense            |
| DELETE   | `/expenses/delete/{id}`      | Delete an expense by ID      |
| GET      | `/expenses/total`            | Get total expense (SUM)      |
| GET      | `/expenses/category-spending`| Category-wise spending       |
| GET      | `/expenses/max-category`     | Highest spending category    |
| GET      | `/expenses/last-five`        | Last 5 transactions          |
| GET      | `/expenses/top-three`        | Top 3 highest expenses       |
| GET      | `/expenses/monthly`          | Monthly total expenses       |
| GET      | `/expenses/budget`           | Budget check                 |

### Category Endpoints

| Method   | URL                          | Description                  |
|----------|------------------------------|------------------------------|
| GET      | `/categories`                | Get all categories           |
| POST     | `/categories/add`            | Add a new category           |

---

## Database Setup (PostgreSQL)

1. Open **pgAdmin** or **psql** terminal
2. Create the database:

```sql
CREATE DATABASE expense_tracker;
```

3. Create the tables:

```sql
CREATE TABLE categories (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE expenses (
    id SERIAL PRIMARY KEY,
    amount DOUBLE PRECISION NOT NULL,
    description VARCHAR(255),
    date DATE NOT NULL,
    category_id INTEGER REFERENCES categories(id)
);
```

4. Add some sample categories:

```sql
INSERT INTO categories (name) VALUES ('Food');
INSERT INTO categories (name) VALUES ('Travel');
INSERT INTO categories (name) VALUES ('Shopping');
```

---

## How to Run

### Backend

1. Make sure PostgreSQL is running
2. Update `src/main/resources/application.properties` with your database username and password
3. Run the project:

```bash
cd expense-tracker
./mvnw spring-boot:run
```

4. Backend starts on **http://localhost:8080**
5. Test by opening http://localhost:8080/expenses in your browser

### Frontend

1. Open a new terminal
2. Go to the frontend folder and start:

```bash
cd expense-tracker/frontend
npm install
npm start
```

3. Frontend opens on **http://localhost:3000**

---

## Sample Console Output

When you run the backend, you will see clean output like this:

```
===== ALL EXPENSES =====
Expense [id=1, amount=200.5, description=Pizza, date=2026-03-22, categoryId=1]
Expense [id=2, amount=500.0, description=delhi to bombay, date=2026-03-23, categoryId=2]

===== TOTAL EXPENSE =====
700.5

===== CATEGORY-WISE SPENDING =====
{1=200.5, 2=500.0}

===== HIGHEST SPENDING CATEGORY =====
{2=500.0}

===== BUDGET CHECK =====
Within budget. Total: 700.5, Budget: 10000.0
```

---

## Author

Built as a learning project using Spring Boot and Spring JDBC.
