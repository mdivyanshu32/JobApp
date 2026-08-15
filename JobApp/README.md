# 🚀 JobApp - Modern Spring Boot Job Portal

A full-stack, production-ready **Job Portal Web Application** built with Java 21, Spring Boot 3, Spring Data JPA, Thymeleaf, and a custom glassmorphism design system. 

It supports full CRUD operations, live client-side & server-side search, seed data initialization, REST API endpoints, dual H2/PostgreSQL database integration, and Docker containerization.

---

## ✨ Features

- 🎨 **Modern Glassmorphism UI**: Dark mode UI with gradient accents, animated tech badges, responsive cards, and clean typography.
- 🔍 **Live Search & Filter**: Real-time filtering by job profile, description, and tech stack tags (Java, React, AWS, Python, Kubernetes, etc.).
- 💼 **Complete CRUD Capabilities**:
  - View all jobs directory & featured hero positions
  - Detailed single job view with application submission modal
  - Post new jobs with experience and multi-tech stack selection
  - Edit existing job posts with pre-filled inputs
  - Delete job posts with confirmation prompts
- 🔌 **REST API Endpoints**: Full `/api/jobs` RESTful API for external mobile or frontend apps.
- ⚡ **Zero-Config Local Execution**: Embedded H2 database runs instantly out-of-the-box with automatically initialized sample data.
- 🐳 **Cloud Deployment Ready**: Docker multi-stage build, `docker-compose.yml` (Spring Boot + PostgreSQL), and Render blueprint config (`render.yaml`).

---

## 🛠️ Tech Stack

- **Backend**: Java 21, Spring Boot 3, Spring Data JPA, Hibernate, Lombok
- **Frontend**: Thymeleaf, HTML5, CSS3, JavaScript (ES6+), Bootstrap 5, Bootstrap Icons
- **Database**: H2 (In-Memory default), PostgreSQL (Production ready)
- **Build & Container**: Maven, Docker, Docker Compose

---

## 🚀 Getting Started Locally

### Prerequisites
- Java 21+ installed (`java -version`)
- Maven (or use bundled `./mvnw`)

### Running the Application

1. **Clone the Repository & Navigate to Directory**:
   ```bash
   cd JobApp
   ```

2. **Run with Maven Wrapper**:
   - On Windows:
     ```cmd
     .\mvnw.cmd spring-boot:run
     ```
   - On Linux/macOS:
     ```bash
     ./mvnw spring-boot:run
     ```

3. **Open in Browser**:
   - Web App: `http://localhost:8080`
   - H2 Database Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:jobdb`, User: `sa`, Password: empty)

---

## 🔌 REST API Reference

The application provides a complete RESTful API under `/api/jobs`:

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/jobs` | Retrieve all job posts |
| `GET` | `/api/jobs?keyword=Java` | Search job posts by keyword or tech stack |
| `GET` | `/api/jobs/{id}` | Get single job post by ID |
| `POST` | `/api/jobs` | Create a new job post |
| `PUT` | `/api/jobs/{id}` | Update an existing job post |
| `DELETE` | `/api/jobs/{id}` | Delete a job post by ID |

---

## 🐳 Docker Deployment

### Run with Docker Compose (Spring Boot + PostgreSQL)
```bash
docker-compose up --build
```
Access the application at `http://localhost:8080`.

### Build & Run Container Manually
```bash
# Build Docker Image
docker build -t jobapp-portal .

# Run Container
docker run -p 8080:8080 jobapp-portal
```

---

## ☁️ Cloud Deployment

- **Render.com**: Connect repository and select `render.yaml` blueprint.
- **Railway / Cloud Run**: Use the included `Dockerfile` directly.
