# Deployment Guide — Task Management System

The application is a single Spring Boot + Thymeleaf web application. Unlike a split frontend/backend project, there is no separate Netlify frontend to connect. Render hosts the complete application and its PostgreSQL database.

## A. Prepare the GitHub repository
1. Extract the project ZIP.
2. Create a GitHub repository, for example `mca-task-management-system`.
3. Upload the contents of this project folder to the repository root.
4. Confirm that `pom.xml`, `Dockerfile`, `render.yaml` and `src/` are at the repository root.
5. Do not upload `target/`, local database files or passwords.

## B. Deploy using Render Blueprint (recommended)
1. Sign in at https://dashboard.render.com/.
2. Select **New → Blueprint**.
3. Connect the GitHub repository containing this project.
4. Render reads `render.yaml`. Review the resources it proposes to create: one Docker web service and one PostgreSQL database.
5. Review the plan and any charges before confirming. Free-tier availability and limits may change.
6. Start the deployment and wait for the build and deploy steps to complete.
7. Open the generated `onrender.com` service URL.

The Blueprint sets `SPRING_PROFILES_ACTIVE=prod` and supplies the database host, port, database name, username and password as environment variables. The production profile builds the JDBC URL from those values.

## C. Verify the deployed application
1. Open the Render URL in a browser.
2. The dashboard should load even if the production database is initially empty.
3. Select **New task**, create a task and save it.
4. Edit the task and change its status.
5. Refresh the page and confirm the record remains stored.
6. Check Render logs if the application does not start.

## D. Manual Render setup (alternative)
If you create the service manually:
- New → Web Service → connect GitHub repository.
- Runtime: Docker.
- Root directory: project root (leave blank if repository root).
- Dockerfile path: `./Dockerfile`.
- Set environment variable `SPRING_PROFILES_ACTIVE` to `prod`.
- Set `DB_HOST`, `DB_PORT`, `DB_NAME`, `SPRING_DATASOURCE_USERNAME` and `SPRING_DATASOURCE_PASSWORD` from the PostgreSQL database details.
- Ensure the database is reachable from the web service using its internal hostname and port.

Never commit production credentials to GitHub. Use the hosting dashboard's environment-variable settings.

## E. Local run
Requirements: JDK 17+ and Maven 3.9+.

```bash
mvn clean test
mvn spring-boot:run
```

Open http://localhost:8080. The local profile uses a file-backed H2 database and seeds three sample tasks on first startup.

## Troubleshooting
- **Build fails:** inspect the Maven/Docker build logs; confirm Java 17 and the project root are correct.
- **Application starts but database connection fails:** check the five production database environment variables and confirm the database is running.
- **No sample tasks in production:** expected; sample data is only seeded in the local profile.
- **Service sleeps or responds slowly:** check the current Render plan and service limits; first request after inactivity may take longer on limited plans.
- **Changes are not visible:** confirm the latest Git commit was deployed and check the service deploy history.
