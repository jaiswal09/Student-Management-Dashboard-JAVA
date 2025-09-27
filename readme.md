# Student Management CRUD Application (Spring Boot & HTML/Tailwind CSS)

This is a fully functional, full-stack CRUD (Create, Read, Update, Delete) application designed to manage student records. The backend is built using **Spring Boot 3.x** and serves a RESTful API, while the frontend is a responsive single-page client built with **plain HTML, JavaScript, and Tailwind CSS**.

## 🚀 Technologies Used

**Backend (REST API):**
* **Java** (JDK 21+)
* **Spring Boot 3.x**
* **Maven** (for dependency management)
* **Spring Data JPA** (for persistence)
* **H2 Database** (in-memory database for testing)

**Frontend (Client):**
* **HTML5** & **JavaScript (ES6+)**
* **Tailwind CSS** (for responsive styling)

## ✨ Features

* **Full CRUD Functionality:** Supports creation, retrieval, updating, and deletion of student records.
* **RESTful API:** Clean, standard endpoints for all operations.
* **CORS Configured:** Explicitly configured to allow local frontend access (e.g., from `http://127.0.0.1:5500`).

## 💻 Setup and Usage

Please refer to the **`SETUP.txt`** file for detailed instructions on running both the backend and frontend.

### Key API Endpoints (Base URL: `http://localhost:8080/api/students`)

| Method | Path | Description |
| :--- | :--- | :--- |
| `GET` | `/` | Retrieves all student records. |
| `GET` | `/{id}` | Retrieves a single student by ID. |
| `POST` | `/` | Creates a new student record. |
| `PUT` | `/{id}` | Updates an existing student record. |
| `DELETE` | `/{id}` | Deletes a student record. |