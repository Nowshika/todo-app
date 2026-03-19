# Todo Application — Full Stack

A full-stack Todo application built with Spring Boot and React. The backend exposes a REST API connected to a PostgreSQL database, while the frontend delivers a clean, modern UI with a Glassmorphism design aesthetic.

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen?style=flat-square&logo=springboot)
![React](https://img.shields.io/badge/React-Vite-blue?style=flat-square&logo=react)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue?style=flat-square&logo=postgresql)

---

## Features

- Create, read, update, and delete tasks
- Mark tasks as complete or incomplete
- Filter tasks by status: All, Active, or Done
- Live task counter with completed task tracking
- Persistent data storage via PostgreSQL
- Responsive Glassmorphism UI

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Backend Framework | Spring Boot 3.2.0 |
| Database | PostgreSQL |
| ORM | Spring Data JPA / Hibernate |
| Frontend | React (Vite) |
| HTTP Client | Axios |
| Styling | Custom CSS |
| Build Tool | Maven |

---

## Project Structure

```
Todo/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/Todo/
│       │       ├── controller/
│       │       │   └── TodoController.java
│       │       ├── model/
│       │       │   └── TodoModel.java
│       │       ├── repository/
│       │       │   └── TodoRepository.java
│       │       ├── service/
│       │       │   └── TodoService.java
│       │       ├── CorsConfig.java
│       │       └── TodoApplication.java
│       └── resources/
│           └── application.properties
├── pom.xml
│
todo-frontend/
└── src/
    ├── api/
    │   └── todoApi.js
    ├── components/
    │   ├── TodoInput.jsx
    │   ├── TodoItem.jsx
    │   └── TodoList.jsx
    ├── App.jsx
    ├── App.css
    └── main.jsx
```

---

## Prerequisites

Ensure the following are installed before running the project:

- [Java 21](https://adoptium.net/)
- [Node.js](https://nodejs.org/)
- [PostgreSQL](https://www.postgresql.org/)
- [IntelliJ IDEA](https://www.jetbrains.com/idea/)
- [Postman](https://www.postman.com/) — optional, for API testing

---

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/todo-app.git
cd todo-app
```

### 2. Set Up the Database

Open pgAdmin or psql and run:

```sql
CREATE DATABASE tododb;
```

### 3. Configure Backend

Update `src/main/resources/application.properties` with your PostgreSQL credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/tododb
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

server.port=8080
```

### 4. Run the Backend

Open the project in IntelliJ IDEA and run `TodoApplication.java`.

The server will start at:
```
http://localhost:8080
```

### 5. Run the Frontend

```bash
cd todo-frontend
npm install
npm run dev
```

The frontend will be available at:
```
http://localhost:5173
```

---

## API Reference

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/todos` | Retrieve all todos |
| POST | `/api/todos` | Create a new todo |
| PUT | `/api/todos/{id}/toggle` | Toggle completion status |
| DELETE | `/api/todos/{id}` | Delete a todo by ID |

### Sample Request — POST /api/todos

```json
{
    "title": "Learn Japanese"
}
```

### Sample Response

```json
{
    "id": 1,
    "title": "Learn Japanese",
    "completed": false
}
```

---

## Roadmap

- [ ] User authentication with Spring Security and JWT
- [ ] Task categories and priority levels
- [ ] Due date support with calendar picker
- [ ] Inline task editing
- [ ] Dark mode
- [ ] Deployment — Railway (backend) and Vercel (frontend)

---

## Author

**Nowshika Mirza**

---

## License

This project is open source and available under the [MIT License](LICENSE).