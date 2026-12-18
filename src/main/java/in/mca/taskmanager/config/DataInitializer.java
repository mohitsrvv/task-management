package in.mca.taskmanager.config;

import in.mca.taskmanager.model.Task;
import in.mca.taskmanager.model.TaskPriority;
import in.mca.taskmanager.model.TaskStatus;
import in.mca.taskmanager.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.LocalDate;

@Configuration
@Profile("local")
public class DataInitializer {
    @Bean
    CommandLineRunner seedTasks(TaskRepository repository) {
        return args -> {
            if (repository.count() > 0) return;
            repository.save(make("Prepare MCA project report", "Complete diagrams, testing and documentation.",
                    TaskPriority.HIGH, TaskStatus.IN_PROGRESS, LocalDate.now().plusDays(3)));
            repository.save(make("Revise Spring Boot concepts", "Review MVC, dependency injection and JPA.",
                    TaskPriority.MEDIUM, TaskStatus.PENDING, LocalDate.now().plusDays(5)));
            repository.save(make("Create deployment checklist", "Verify environment variables and database connection.",
                    TaskPriority.LOW, TaskStatus.COMPLETED, LocalDate.now().minusDays(1)));
        };
    }

    private Task make(String title, String description, TaskPriority priority,
                      TaskStatus status, LocalDate dueDate) {
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setPriority(priority);
        task.setStatus(status);
        task.setDueDate(dueDate);
        return task;
    }
}
