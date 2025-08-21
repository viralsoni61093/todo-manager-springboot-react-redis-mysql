# Todo Backend API

This is a Spring Boot backend application for managing Todo items. It provides a RESTful API for creating, reading, updating, and deleting todos, with support for caching (e.g., Redis).

## Features
- CRUD operations for Todo items
- RESTful API endpoints
- Caching support (Spring Cache, Redis-ready)
- Cross-origin resource sharing (CORS) enabled for frontend integration

## Project Structure
```
src/main/java/com/example/demo/
├── TodoApplication.java         # Main Spring Boot application
├── config/
│   └── RedisConfig.java         # Caching configuration
├── controller/
│   └── TodoController.java      # REST API endpoints
├── model/
│   └── Todo.java                # JPA entity for Todo
├── repository/
│   └── TodoRepository.java      # Spring Data JPA repository
├── service/
│   └── TodoService.java         # Business logic and caching
src/main/resources/
└── application.properties       # Application configuration
```

## API Endpoints
| Method | Endpoint         | Description              |
|--------|------------------|--------------------------|
| GET    | `/api/todos`     | Get all todos            |
| POST   | `/api/todos`     | Add a new todo           |
| PUT    | `/api/todos/{id}`| Update an existing todo  |
| DELETE | `/api/todos/{id}`| Delete a todo by id      |

## Getting Started

### Prerequisites
- Java 17 or later
- Maven
- (Optional) Redis server for caching

### Build and Run
1. **Clone the repository:**
   ```sh
   git clone <repo-url>
   cd backend
   ```
2. **Build the project:**
   ```sh
   mvn clean install
   ```
3. **Run the application:**
   ```sh
   mvn spring-boot:run
   ```
   The API will be available at `http://localhost:8080`.

### Configuration
- Edit `src/main/resources/application.properties` to configure database, cache, and other settings.

## Caching
- Caching is enabled via Spring Cache abstraction. To use Redis, ensure a Redis server is running and configure the connection in `application.properties`.

## License
This project is licensed under the MIT License.

---

*For any questions or issues, please open an issue in the repository.*

