# MCA Viva Preparation — Task Management System

## 1. One-minute project introduction
“My project is a Task Management System developed using Java 17 and Spring Boot 3. It allows a user to create, view, edit and delete tasks, set a priority and due date, change task status and filter the task list. The user interface is built with Thymeleaf. Spring MVC handles requests, Spring Data JPA manages persistence and the application uses H2 locally and PostgreSQL when deployed. The project follows a layered architecture with controller, service, repository and model components.”

## 2. Demonstration order
1. Open the dashboard and explain the four summary counters.
2. Create a task with title, description, priority and due date.
3. Edit the task title or description.
4. Change its status from Pending to In Progress and then Completed.
5. Filter by status and priority.
6. Delete a task and confirm it disappears.
7. Explain the database table and show the source package structure.
8. If deployed, open the public Render URL and repeat one CRUD operation.

## 3. Important classes
- `TaskManagementApplication`: Spring Boot entry point.
- `Task`: JPA entity mapped to the `tasks` table.
- `TaskStatus`: fixed workflow values.
- `TaskPriority`: fixed priority values.
- `TaskRepository`: Spring Data JPA repository.
- `TaskService`: business operations and transaction boundary.
- `TaskController`: HTTP routes and form handling.
- `DataInitializer`: local sample data only.

## 4. Common viva questions and answers

**Q1. What is Spring Boot?**  
Spring Boot is a framework built on Spring that simplifies application setup through auto-configuration, starter dependencies and embedded server support.

**Q2. Why did you choose Spring Boot?**  
It reduces configuration work and provides an established structure for building Java web applications.

**Q3. What is Thymeleaf?**  
Thymeleaf is a server-side Java template engine. It renders HTML pages using model attributes supplied by a Spring MVC controller.

**Q4. What is MVC?**  
Model–View–Controller separates application data, presentation and request handling. In this project, Task is model data, Thymeleaf templates are views and TaskController handles requests.

**Q5. What is dependency injection?**  
Dependency injection means an object receives its dependencies from an external container. Spring creates and injects the TaskRepository into TaskService and TaskService into TaskController.

**Q6. What is a JPA entity?**  
An entity is a Java class mapped to a database table. The Task class is mapped to the tasks table.

**Q7. What is Hibernate?**  
Hibernate is an ORM framework and a common implementation of the JPA specification. It maps Java objects to relational rows.

**Q8. What is Spring Data JPA?**  
It provides repository abstractions that reduce boilerplate database-access code. Extending JpaRepository supplies common CRUD methods.

**Q9. What is the repository layer?**  
It is responsible for data access. TaskRepository defines persistence operations and queries.

**Q10. Why is there a service layer?**  
The service layer contains application/business operations and keeps the controller focused on HTTP request handling.

**Q11. What does @Controller do?**  
It marks a class as a Spring MVC controller that handles web requests and typically returns view names.

**Q12. What does @GetMapping do?**  
It maps an HTTP GET request to a handler method.

**Q13. What does @PostMapping do?**  
It maps an HTTP POST request to a handler method, commonly used here for create, update, delete and status changes.

**Q14. What does @Entity do?**  
It marks a class as a JPA entity that can be persisted in a database.

**Q15. What does @Id mean?**  
It marks the primary-key field of an entity.

**Q16. What is @GeneratedValue?**  
It specifies how a primary-key value is generated.

**Q17. Why use EnumType.STRING?**  
It stores enum names as strings, making stored values more readable and avoiding dependence on enum ordinal positions.

**Q18. What is CRUD?**  
Create, Read, Update and Delete—the four basic data operations.

**Q19. What is validation?**  
Validation checks whether user input satisfies rules before the application processes or stores it. This project uses @NotBlank and @Size.

**Q20. What is BindingResult?**  
It holds validation and binding errors for a submitted form. The controller checks it before saving.

**Q21. What is the purpose of @Transactional?**  
It defines a transaction boundary so related persistence operations can be committed or rolled back as a unit.

**Q22. Why use H2 locally and PostgreSQL in production?**  
H2 makes local setup quick and self-contained. PostgreSQL is used as a persistent relational database for hosted deployment.

**Q23. What is Maven?**  
Maven is a build and dependency-management tool. It downloads dependencies, compiles source code, runs tests and packages the application.

**Q24. What is Docker?**  
Docker packages an application and its runtime environment into an image so it can run consistently on a supported host.

**Q25. What is the difference between @Service and @Repository?**  
@Service identifies business/service components. @Repository identifies persistence components and may translate persistence exceptions. Spring Data creates the repository implementation.

**Q26. What are the limitations of your project?**  
The current version is single-user and does not include authentication, team collaboration, notifications or file attachments. It is an academic prototype rather than a hardened production system.

**Q27. What can be added in future?**  
Authentication, user roles, team assignment, reminders, recurring tasks, pagination, REST APIs, audit history and automated integration testing.

## 5. Important honesty points
- Do not claim login or multi-user functionality; it is not implemented.
- Do not claim email reminders or team assignment; they are future enhancements.
- Run `mvn clean test` and `mvn spring-boot:run` before claiming successful execution.
- Capture screenshots from the actual final application.
- Explain the code in the submitted source rather than memorising unsupported claims.
