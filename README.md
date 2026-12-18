# Task Management System — MCA Mini Project

A simple task organiser built with Java 17, Spring Boot 3, Thymeleaf, Spring Data JPA and H2/PostgreSQL.

## Features
- Create, view, update and delete tasks (CRUD).
- Set task status: Pending, In Progress or Completed.
- Set priority: Low, Medium or High.
- Add descriptions and due dates.
- Filter by status and priority.
- Dashboard counters and overdue indication.
- Server-side validation.
- Local H2 database; PostgreSQL profile for deployment.

## Run locally
Requirements: JDK 17+ and Maven 3.9+.

```bash
mvn spring-boot:run
```

Open http://localhost:8080. The local profile uses a file-backed H2 database at `./data/taskdb` and inserts three sample tasks on first startup.

Alternative:
```bash
mvn clean test
mvn clean package
java -jar target/task-management-system-1.0.0.jar
```

H2 console (local profile only): http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:file:./data/taskdb`
- User: `sa`
- Password: blank

## Deploy to Render
1. Push this project to a GitHub repository.
2. In Render, select **New → Blueprint** and connect the repository.
3. Render reads `render.yaml`, creates a PostgreSQL database and Docker web service. The application constructs its JDBC URL from the database host, port and name environment variables.
4. Wait for deployment and open the generated `onrender.com` URL.
5. The app uses `SPRING_PROFILES_ACTIVE=prod` and the database connection values supplied by Render.

If using manual Web Service creation, select Docker, set the root directory to the project root, and configure:
- `SPRING_PROFILES_ACTIVE=prod`
- `DB_HOST`, `DB_PORT` and `DB_NAME` from your PostgreSQL connection details
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`

Do not commit production credentials to GitHub.

## Important project scope
This is a single-user academic task manager without authentication or multi-user access control. It is suitable as an MCA mini-project demonstration, not as a hardened multi-tenant production service. The local profile includes sample records; production starts with an empty database.

## Project details for report
Student: Mohit Srivastava
Roll No.: 2500590140023
Programme: MCA
Institute: Lal Bahadur Shastri Institute of Management and Development Studies, Lucknow
University: Dr. A.P.J. Abdul Kalam Technical University, Lucknow
Project Guide: Dr. Anshuman Mishra
