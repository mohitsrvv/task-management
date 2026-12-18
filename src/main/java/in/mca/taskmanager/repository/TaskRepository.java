package in.mca.taskmanager.repository;

import in.mca.taskmanager.model.Task;
import in.mca.taskmanager.model.TaskStatus;
import in.mca.taskmanager.model.TaskPriority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findAllByOrderByCreatedAtDesc();
    List<Task> findByStatusOrderByCreatedAtDesc(TaskStatus status);
    List<Task> findByPriorityOrderByCreatedAtDesc(TaskPriority priority);

    @Query("select count(t) from Task t where t.status = :status")
    long countByStatus(TaskStatus status);
}
