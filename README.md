# Todo Manager: Spring Boot, React, Redis, MySQL

A full-stack Todo Manager application built with Spring Boot (Java) for the backend, React for the frontend, Redis for caching, and MySQL for persistent storage. The project is containerized using Docker and supports local and containerized development.

---

## Table of Contents
- [Features](#features)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Quick Start: Docker Compose (Recommended)](#quick-start-docker-compose-recommended)
- [Manual Setup (Local Development)](#manual-setup-local-development)
  - [Backend Setup](#backend-setup)
  - [Frontend Setup](#frontend-setup)
- [Environment Configuration](#environment-configuration)
- [Useful Commands](#useful-commands)
- [Troubleshooting](#troubleshooting)

---

## Features
- Create, read, update, and delete (CRUD) todos
- Fast caching with Redis
- Persistent storage with MySQL
- Modern React frontend
- Dockerized for easy deployment

---

## Project Structure
```
root/
  backend/        # Spring Boot backend (Java)
  frontend/       # React frontend (JavaScript)
  docker-compose.yml
```

---

## Prerequisites
- [Docker & Docker Compose](https://www.docker.com/) (for recommended setup)
- [Java 17+](https://adoptopenjdk.net/) (only if running backend locally)
- [Node.js 18+ and npm](https://nodejs.org/) (only if running frontend locally)
- [MySQL](https://www.mysql.com/) (only if running backend locally)
- [Redis](https://redis.io/) (only if running backend locally)

---

## Quick Start: Docker Compose (Recommended)

The easiest way to run the entire stack is with Docker Compose. This will start the backend, frontend, MySQL, and Redis containers together.

```sh
docker-compose up --build
```

- Access the frontend at [http://localhost:3000](http://localhost:3000)
- The backend API will be available at [http://localhost:8080](http://localhost:8080)

To stop all services:
```sh
docker-compose down
```

---

## Manual Setup (Local Development)

If you prefer to run the backend and frontend locally (without Docker Compose), follow these steps:

### Backend Setup

```
cd backend
# Build the project
./mvnw clean install   # or mvn clean install
# Run the backend
./mvnw spring-boot:run # or mvn spring-boot:run
```

- Configure `src/main/resources/application.properties` for MySQL and Redis connection details.

### Frontend Setup

```
cd frontend
npm install
npm start
```

- The frontend will run on [http://localhost:3000](http://localhost:3000) by default.

---

## Environment Configuration

- **Backend:**
  - Edit `backend/src/main/resources/application.properties` for DB and Redis settings.
- **Frontend:**
  - Edit `frontend/src/api.js` if you need to change the backend API URL.
- **Docker Compose:**
  - Edit `docker-compose.yml` to adjust service ports or environment variables.

---

## Useful Commands

- **Backend:**
  - Build: `./mvnw clean install` or `mvn clean install`
  - Run: `./mvnw spring-boot:run` or `mvn spring-boot:run`
- **Frontend:**
  - Install deps: `npm install`
  - Start: `npm start`
  - Build: `npm run build`
- **Docker Compose:**
  - Start all: `docker-compose up --build`
  - Stop all: `docker-compose down`

---

## Troubleshooting

- **Port Conflicts:**
  - Ensure ports 3000 (frontend), 8080 (backend), 3306 (MySQL), and 6379 (Redis) are free.
- **Database Connection Issues:**
  - Check MySQL and Redis credentials in `application.properties` and `docker-compose.yml`.
- **Docker Issues:**
  - Run with admin privileges if needed.
  - Use `docker-compose logs` to view service logs.

---

## License
This project is for educational/demo purposes.
