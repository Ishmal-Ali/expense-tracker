Expense Tracker App

A simple Java Spring Boot application to manage and track personal expenses.
This project helps users log their expenses, categorize them, and manage their budget effectively.

Features

User authentication (login/register)
Add new expenses
Update or delete expenses
View all expenses
Categorize expenses (e.g., food, travel, bills)
REST API endpoints for easy integration

Tech Stack

Backend: Java, Spring Boot
Database: MySQL 
Tools: Spring Tool Suite (STS), Postman, Maven
Version Control: Git & GitHub

Project Structure

expense-tracker/
│── src/main/java/com/example/expensetracker
│   ├── controller/   # REST controllers
│   ├── model/        # Entity classes
│   ├── repository/   # JPA repositories
│   ├── service/      # Business logic
│   └── ExpenseTrackerApplication.java
│
│── src/main/resources
│   ├── application.properties  # Database config
│
│── pom.xml  # Maven dependencies

Setup & Run

1. Clone the repository
git clone https://github.com/Ishmal-Ali/expense-tracker.git
cd expense-tracker

2. Configure Database

Edit src/main/resources/application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/expense_db
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update

3. Run the App

mvn spring-boot:run

App will run on:

http://localhost:8080

📬 API Endpoints (Sample)

POST /api/expenses → Add new expense
GET /api/expenses → Get all expenses
PUT /api/expenses/{id} → Update expense
DELETE /api/expenses/{id} → Delete expense
Use Postman or cURL to test the APIs.

Contributing

Feel free to fork this repo and contribute improvements.

👨‍💻 Author

Ishmal Ali
GitHub: Ishmal-Ali
LinkedIn: (www.linkedin.com/in/ishmal-ali-2919a1247)
