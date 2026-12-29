# Employee Management System

## 1. Project Architecture

The Employee Management System follows a frontend and backend architecture.

- **Frontend:** Angular
- **Backend:** Java Spring Boot
- **Database:** PostgreSQL
- **Database Management:** pgAdmin 4

The frontend communicates with the backend through REST APIs, and the backend interacts with the PostgreSQL database.

## 2. Frontend Structure (Angular)

The frontend was developed using Angular CLI in Visual Studio Code.

### Folder Structure

```text
frontend/
│
└── employee-management-ui/
    │
    ├── src/
    │   ├── app/
    │   │   ├── components/
    │   │   │   ├── dashboard/
    │   │   │   ├── employee-list/
    │   │   │   └── employee-form/
    │   │   │
    │   │   ├── services/
    │   │   │   └── employee.service.ts
    │   │   │
    │   │   ├── models/
    │   │   │   └── employee.ts
    │   │   │
    │   │   ├── app.component.ts
    │   │   └── app.routes.ts
    │   │
    │   ├── styles.css
    │   └── index.html
    │
    ├── angular.json
    ├── package.json
    └── tsconfig.json
```

### Frontend Responsibilities

- Designing the employee dashboard.
- Creating employee registration forms.
- Displaying employee details.
- Implementing search functionality.
- Performing CRUD operations through backend APIs.
- Implementing form validation.
- Designing a responsive user interface.

## 3. Backend Structure (Java Spring Boot)

The backend handles business logic, API requests, and database operations.

### Folder Structure

```text
backend/
│
└── employee-management/
    │
    └── src/
        └── main/
            ├── java/
            │   └── com.example.employee/
            │       │
            │       ├── controller/
            │       │   └── EmployeeController.java
            │       │
            │       ├── service/
            │       │   └── EmployeeService.java
            │       │
            │       ├── repository/
            │       │   └── EmployeeRepository.java
            │       │
            │       ├── model/
            │       │   └── Employee.java
            │       │
            │       └── EmployeeApplication.java
            │
            └── resources/
                └── application.properties
```

### Backend Responsibilities

- Handling HTTP requests.
- Implementing business logic.
- Managing employee information.
- Connecting to PostgreSQL.
- Performing database operations.
- Returning responses to the Angular frontend.

## 4. Database Structure (PostgreSQL)

PostgreSQL is used to store employee information.

### Employee Table

| Column | Data Type |
|---|---|
| id | SERIAL PRIMARY KEY |
| name | VARCHAR(100) |
| email | VARCHAR(100) |
| department | VARCHAR(100) |
| salary | DECIMAL(10,2) |

### Database Tool

pgAdmin 4 is used for:

- Creating databases.
- Creating employee tables.
- Executing SQL queries.
- Viewing employee records.
- Managing database information.

## 5. CRUD Operations

CRUD stands for Create, Read, Update, and Delete.

The application supports the following employee management operations:

### 1. Create (Add Employee)

- Enter employee details in the registration form.
- Validate the input fields.
- Send employee information to the backend.
- Store employee details in PostgreSQL.

### 2. Read (View Employees)

- Retrieve employee records from the database.
- Display employee information on the dashboard.
- View individual employee details.
- Search employee records.

### 3. Update (Edit Employee)

- Select an existing employee.
- Display employee information in the form.
- Modify employee details.
- Save the updated information in the database.

### 4. Delete (Remove Employee)

- Select an employee record.
- Confirm the deletion.
- Send the delete request to the backend.
- Remove the employee record from PostgreSQL.

## 6. REST API Endpoints

The following is a proposed REST API structure for employee CRUD operations.

| Method | Endpoint | Operation |
|---|---|---|
| POST | /api/employees | Add Employee |
| GET | /api/employees | Get All Employees |
| GET | /api/employees/{id} | Get Employee By ID |
| PUT | /api/employees/{id} | Update Employee |
| DELETE | /api/employees/{id} | Delete Employee |

## 7. Application Workflow

```text
       ANGULAR FRONTEND
              |
              |
         User Interface
              |
              |
          HTTP Requests
              |
              |
       JAVA SPRING BOOT
              |
       ----------------
       |      |       |
   Controller Service Repository
                      |
                      |
                 POSTGRESQL
                      |
                      |
               Database Records
```

## 8. Development Tools

| Tool | Usage |
|---|---|
| Angular CLI | Frontend project development |
| Visual Studio Code | Angular code development |
| Eclipse IDE | Java backend development |
| PostgreSQL | Database management |
| pgAdmin 4 | Database administration |
| Node.js | Angular runtime environment |
| npm | Package management |
| Git | Version control |
| GitHub | Source code hosting |

## 9. Project Outcome

Successfully developed an Employee Management System with frontend, backend, and database components.

The project demonstrates practical knowledge of Angular development, Java backend development, REST API integration, PostgreSQL database management, and CRUD operations.
## Backend Development – Eclipse IDE

The backend of the Employee Management System is developed using Java in Eclipse IDE.

### Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Eclipse IDE

### Backend Project Structure

```text
EmployeeManagementSystem/
│
├── src/main/java/
│   └── com.example.employee/
│       │
│       ├── controller/
│       │   └── EmployeeController.java
│       │
│       ├── service/
│       │   └── EmployeeService.java
│       │
│       ├── repository/
│       │   └── EmployeeRepository.java
│       │
│       ├── model/
│       │   └── Employee.java
│       │
│       └── EmployeeApplication.java
│
├── src/main/resources/
│   └── application.properties
│
├── src/test/java/
│
└── pom.xml
```

### Backend Layer Explanation

**1. Model Layer**
- Creates the Employee entity.
- Defines employee attributes.
- Maps Java objects to database tables.

**2. Repository Layer**
- Handles database communication.
- Performs database operations using JPA.
- Extends JpaRepository.

**3. Service Layer**
- Contains business logic.
- Processes employee information.
- Handles CRUD operations.

**4. Controller Layer**
- Handles HTTP requests.
- Exposes REST API endpoints.
- Sends responses to Angular frontend.

### CRUD Operations

| Operation | HTTP Method | Description |
|---|---|---|
| Create | POST | Add a new employee |
| Read | GET | Display employee records |
| Update | PUT | Modify employee details |
| Delete | DELETE | Remove employee records |

### Database Configuration

PostgreSQL is used as the backend database, and pgAdmin 4 is used to manage the database.

### Development Environment

- Eclipse IDE – Java backend development.
- Visual Studio Code – Angular frontend development.
- Angular CLI – Frontend project creation.
- PostgreSQL – Database storage.
- pgAdmin 4 – Database administration.
- Maven – Java dependency management.
