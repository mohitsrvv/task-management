package in.mca.taskmanager.service;

import in.mca.taskmanager.model.Task;
import in.mca.taskmanager.model.TaskPriority;
import in.mca.taskmanager.model.TaskStatus;
import in.mca.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Task> findTasks(TaskStatus status, TaskPriority priority) {
        return repository.findAllByOrderByCreatedAtDesc().stream()
                .filter(t -> status == null || t.getStatus() == status)
                .filter(t -> priority == null || t.getPriority() == priority)
                .toList();
    }

    @Transactional(readOnly = true)
    public Task findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found: " + id));
    }

    public Task save(Task task) {
        return repository.save(task);
    }

    public Task update(Long id, Task form) {
        Task existing = findById(id);
        existing.setTitle(form.getTitle());
        existing.setDescription(form.getDescription());
        existing.setStatus(form.getStatus());
        existing.setPriority(form.getPriority());
        existing.setDueDate(form.getDueDate());
        return repository.save(existing);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Task not found: " + id);
        }
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public long countAll() { return repository.count(); }

    @Transactional(readOnly = true)
    public long countByStatus(TaskStatus status) { return repository.countByStatus(status); }

    @Transactional(readOnly = true)
    public List<Task> findAll() { return repository.findAllByOrderByCreatedAtDesc(); }
}
