# Smart Expense Tracker API

## Project Overview

Smart Expense Tracker API is a RESTful web service built using Spring Boot that allows users to manage their personal expenses. Data is stored in memory without using a database.

## Features

- Add a new expense
- View all expenses
- Filter expenses by category
- Calculate total expenses
- Calculate total expenses by category
- Delete an expense

## Technologies Used

- Java 20
- Spring Boot
- Maven
- REST API

## Project Structure

```
src
 ├── main
 │   ├── controller
 │   ├── model
 │   ├── repository
 │   ├── service
 │   └── ExpenseTrackerApplication
 └── test
```

## Installation

Clone the repository

```
git clone <repository-url>
```

Move to project directory

```
cd expense-tracker
```

Install dependencies

```
mvn clean install
```

## Run the Application

```
mvn spring-boot:run
```

Application runs on

```
http://localhost:8080
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /expenses | Add Expense |
| GET | /expenses | View All Expenses |
| GET | /expenses/category/{category} | Filter by Category |
| GET | /expenses/total | Total Expenses |
| GET | /expenses/total/{category} | Total by Category |
| DELETE | /expenses/{id} | Delete Expense |

## Running Tests

```
mvn test
```