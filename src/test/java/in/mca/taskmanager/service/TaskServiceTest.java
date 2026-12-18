package in.mca.taskmanager.service;

import in.mca.taskmanager.model.Task;
import in.mca.taskmanager.model.TaskPriority;
import in.mca.taskmanager.model.TaskStatus;
import in.mca.taskmanager.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {
    @Mock TaskRepository repository;
    @InjectMocks TaskService service;

    @Test
    void saveDelegatesToRepository() {
        Task task = new Task();
        task.setTitle("Prepare report");
        when(repository.save(task)).thenReturn(task);

        Task saved = service.save(task);

        assertEquals("Prepare report", saved.getTitle());
        verify(repository).save(task);
    }

    @Test
    void updateChangesEditableFields() {
        Task existing = new Task();
        existing.setTitle("Old title");
        existing.setStatus(TaskStatus.PENDING);
        when(repository.findById(7L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Task form = new Task();
        form.setTitle("New title");
        form.setDescription("Updated");
        form.setStatus(TaskStatus.COMPLETED);
        form.setPriority(TaskPriority.HIGH);

        Task updated = service.update(7L, form);

        assertEquals("New title", updated.getTitle());
        assertEquals(TaskStatus.COMPLETED, updated.getStatus());
        assertEquals(TaskPriority.HIGH, updated.getPriority());
    }

    @Test
    void missingTaskThrowsException() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> service.findById(99L));
    }
}
