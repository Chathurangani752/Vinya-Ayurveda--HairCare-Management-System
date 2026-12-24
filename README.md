# Vinya Ayurveda – Hair Care Management System

Group 21 (Team Tetro) – EER4189 Software Design in Group project.

## Local Setup

### 1. Database (MySQL via XAMPP)
1. Start **MySQL** in XAMPP Control Panel (`localhost:3306`).
2. Create/import the database (`vinya_ayurveda_db`) and seed initial products and recommendation rules.

### 2. Backend (Spring Boot)
1. Open the `backend/` folder.
2. Check database credentials in `application.properties` (do not commit real passwords/secrets).
3. Run the application (`./mvnw spring-boot:run` or via IDE on `http://localhost:8080`).

### 3. Frontend
1. Serve the HTML/JS pages locally (e.g., VS Code Live Server on `http://127.0.0.1:5501`).
2. Open `index.html` and verify API calls to `localhost:8080`.
