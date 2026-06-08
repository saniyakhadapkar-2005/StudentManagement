# Student Management System

## Overview

A Student Management System developed using Spring Boot, Spring Data JPA, and MySQL. The application provides RESTful APIs to manage student records efficiently through CRUD operations.

## Features

* Add new students
* View all students
* View student details by ID
* Update student information
* Delete student records
* RESTful API architecture
* MySQL database integration
* Layered architecture (Controller, Service, Repository)

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* Git & GitHub
* REST APIs

## Project Structure

src/
├── controller/
├── service/
├── repository/
├── model/
└── config/

## API Endpoints

| Method | Endpoint       | Description       |
| ------ | -------------- | ----------------- |
| GET    | /students      | Get all students  |
| GET    | /students/{id} | Get student by ID |
| POST   | /students      | Add a new student |
| PUT    | /students/{id} | Update student    |
| DELETE | /students/{id} | Delete student    |

## How to Run

1. Clone the repository
2. Configure MySQL database in application.properties
3. Run the application

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

## Learning Outcomes

* Spring Boot fundamentals
* REST API development
* CRUD operations
* Database integration with MySQL
* Spring Data JPA
* Git and GitHub workflow

## Author

Saniya Khadapkar
