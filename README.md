# 💰 Personal Expense Tracker

A Java-based web application developed using Spring Boot to manage personal expenses, track monthly spending, and monitor budgets.

## 📌 Project Overview

The Personal Expense Tracker helps users record and manage their daily expenses while keeping track of their monthly financial limits.

Users can add, view, edit, and delete transactions, set a monthly budget, and monitor their remaining balance through a simple dashboard.

## ✨ Features

- **Expense Management:** Add, view, edit, and delete expenses.
- **Monthly Budget:** Set a budget for the current month.
- **Expense Tracking:** Monitor total and daily expenses.
- **Budget Monitoring:** Calculate monthly spending and remaining balance.
- **Budget Progress:** Visual progress bar showing budget usage.
- **Input Validation:** Prevent invalid or incomplete expense entries.
- **Data Persistence:** Store expense and budget information using an H2 database.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 25 | Programming Language |
| Spring Boot 4.2.0 | Backend Framework |
| Spring MVC | Web Application |
| Spring Data JPA | Database Operations |
| Hibernate | ORM |
| H2 Database | Database |
| Thymeleaf | Frontend Template Engine |
| HTML5 | Structure |
| CSS3 | Styling |
| Maven | Build Management |
| VS Code | Development Environment |

## 📂 Project Structure

```text
personal-expense-tracker/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/keerthana/personal_expense_tracker/
│       │       ├── controller/
│       │       ├── entity/
│       │       ├── repository/
│       │       ├── service/
│       │       └── config/
│       │
│       └── resources/
│           ├── templates/
│           │   ├── expenses.html
│           │   ├── expense-form.html
│           │   └── budget-form.html
│           │
│           └── application.properties
│
├── data/
├── pom.xml
└── README.md
```

## ⚙️ Installation and Setup

### Prerequisites

- Java JDK 25
- Maven
- Visual Studio Code or any Java IDE

### Steps to Run

1. Clone the repository:

```bash
git clone https://github.com/keerthana-767/personal-expense-tracker.git
```

2. Navigate to the project directory:

```bash
cd personal-expense-tracker
```

3. Run the application on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

4. Open your browser and visit:

```text
http://localhost:8080/expenses
```

## 🗄️ Database Configuration

This project uses an H2 file-based database.

- Database: H2
- Database Name: expensedb
- Username: sa
- Password: Empty

H2 Console:

```text
http://localhost:8080/h2-console
```

## 🎯 Learning Outcomes

- Understanding Spring Boot application architecture.
- Implementing CRUD operations.
- Working with Spring Data JPA and Hibernate.
- Integrating an H2 database.
- Implementing server-side validation.
- Performing financial calculations using BigDecimal.
- Developing dynamic web pages using Thymeleaf.

## 🚀 Future Enhancements

- Expense category-wise analysis.
- Monthly expense reports.
- Interactive charts and visualizations.
- User authentication and authorization.
- Export expense reports to PDF or Excel.

## 👩‍💻 Developer

**Keerthana V**

B.Tech Information Technology

---

⭐ If you find this project useful, consider giving it a star!