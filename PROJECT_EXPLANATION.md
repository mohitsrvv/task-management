# Project Walkthrough

## Request flow
Browser → TaskController → TaskService → TaskRepository → Database.
The controller receives the request and binds form data. The service applies application operations. The repository persists or retrieves entities. Thymeleaf renders the model returned by the controller.

## Create task
GET /tasks/new displays the form. POST /tasks binds submitted values to Task. Bean Validation checks title and description. If validation fails, the same form is rendered with messages. If valid, TaskService.save persists the entity and the browser is redirected to /.

## Edit task
GET /tasks/{id}/edit loads the existing task. POST /tasks/{id} updates editable fields on the existing entity. Generated id and createdAt values are preserved.

## Delete task
POST /tasks/{id}/delete checks that the identifier exists and deletes the row. The controller redirects to the dashboard with a flash message.

## Status change
POST /tasks/{id}/status loads the task, sets the selected TaskStatus and saves it. The list form submits when the dropdown changes.

## Database profiles
Local uses H2 at ./data/taskdb. Production uses PostgreSQL with DB_HOST, DB_PORT, DB_NAME, SPRING_DATASOURCE_USERNAME and SPRING_DATASOURCE_PASSWORD. Select the production profile with SPRING_PROFILES_ACTIVE=prod.

## Main design decision
Thymeleaf is used instead of React so the project remains one Spring Boot application. This reduces deployment complexity and is easier to explain in an MCA mini-project viva.
