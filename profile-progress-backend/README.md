# Vinya Ayurveda – Customer Profile & Hair Progress

A starter module for a group project using Java Spring Boot, MySQL, HTML, CSS, JavaScript, Bootstrap, and Chart.js.

## Included
- Customer profile page: hair type, scalp type, concerns, update profile, recommendations.
- Hair progress page: hair length, hair-fall observation, products/treatments, notes, history and chart.
- Spring Boot REST API, JPA entities and repositories.
- Yellow, ash-grey and black theme.
- Vinya Ayurveda wordmark/logo treatment linking to the official website.

## Important integration note
Your group already has Spring Security and login/registration. **Do not create a second login system.**
This starter reads the signed-in customer's email/username from Spring Security's `Authentication.getName()`. In `CurrentCustomerService.java`, change `currentEmail()` if your group's login stores a different identifier. The customer email must match the `customer_email` column in the profile table.

This project is supplied as a starter that you can copy into your existing Spring Boot project. If you run it as a separate project, configure your MySQL database in `src/main/resources/application.properties` and add your group's security configuration/login setup.

## Requirements
- Java 17+
- Maven
- MySQL
- Your existing Spring Security configuration for authenticated API calls

## Database
Create a database:
```sql
CREATE DATABASE vinya_haircare;
```
Then update the database name, username, and password in `application.properties`.
For local development, `spring.jpa.hibernate.ddl-auto=update` creates/updates the tables automatically. For production, use database migrations instead.

## Run
From the project folder:
```bash
mvn spring-boot:run
```
Open:
- `http://localhost:8080/profile`
- `http://localhost:8080/progress`

These pages expect an authenticated session when connected to your group's existing Spring Security. If your login system is not yet connected, API calls will not know which customer is signed in.

## Copy into your existing project
Copy:
- Java classes into your project's matching `src/main/java/...` packages (update package names if necessary).
- HTML pages into `src/main/resources/templates/`.
- CSS and JS into `src/main/resources/static/css/` and `src/main/resources/static/js/`.
- Add the required Maven dependencies from this project's `pom.xml` to your existing `pom.xml` rather than replacing the group pom.xml.

## API endpoints
- `GET /api/haircare/profile`
- `PUT /api/haircare/profile`
- `GET /api/haircare/progress`
- `POST /api/haircare/progress`
- `DELETE /api/haircare/progress/{id}` (only the signed-in customer's own record can be deleted)

## Logo
The header includes a styled Vinya Ayurveda wordmark and leaf mark, linked to the official website. The actual logo asset URL could not be confirmed from the accessible text view of the old website, so this avoids embedding an unverified third-party image URL. Replace the wordmark with the official image file if you download it from the site's header.
