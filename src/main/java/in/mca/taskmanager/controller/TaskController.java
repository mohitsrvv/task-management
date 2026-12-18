package in.mca.taskmanager.controller;

import in.mca.taskmanager.model.Task;
import in.mca.taskmanager.model.TaskPriority;
import in.mca.taskmanager.model.TaskStatus;
import in.mca.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String dashboard(@RequestParam(required = false) TaskStatus status,
                            @RequestParam(required = false) TaskPriority priority,
                            Model model) {
        model.addAttribute("tasks", service.findTasks(status, priority));
        model.addAttribute("selectedStatus", status);
        model.addAttribute("selectedPriority", priority);
        model.addAttribute("statuses", TaskStatus.values());
        model.addAttribute("priorities", TaskPriority.values());
        model.addAttribute("totalTasks", service.countAll());
        model.addAttribute("pendingTasks", service.countByStatus(TaskStatus.PENDING));
        model.addAttribute("inProgressTasks", service.countByStatus(TaskStatus.IN_PROGRESS));
        model.addAttribute("completedTasks", service.countByStatus(TaskStatus.COMPLETED));
        return "tasks/list";
    }

    @GetMapping("/tasks/new")
    public String newTask(Model model) {
        model.addAttribute("task", new Task());
        model.addAttribute("statuses", TaskStatus.values());
        model.addAttribute("priorities", TaskPriority.values());
        model.addAttribute("pageTitle", "Create task");
        return "tasks/form";
    }

    @PostMapping("/tasks")
    public String create(@Valid @ModelAttribute("task") Task task,
                         BindingResult result, Model model,
                         RedirectAttributes redirect) {
        if (result.hasErrors()) {
            model.addAttribute("statuses", TaskStatus.values());
            model.addAttribute("priorities", TaskPriority.values());
            model.addAttribute("pageTitle", "Create task");
            return "tasks/form";
        }
        service.save(task);
        redirect.addFlashAttribute("successMessage", "Task created successfully.");
        return "redirect:/";
    }

    @GetMapping("/tasks/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("task", service.findById(id));
        model.addAttribute("statuses", TaskStatus.values());
        model.addAttribute("priorities", TaskPriority.values());
        model.addAttribute("pageTitle", "Edit task");
        return "tasks/form";
    }

    @PostMapping("/tasks/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("task") Task task,
                         BindingResult result, Model model,
                         RedirectAttributes redirect) {
        if (result.hasErrors()) {
            task.setId(id);
            model.addAttribute("statuses", TaskStatus.values());
            model.addAttribute("priorities", TaskPriority.values());
            model.addAttribute("pageTitle", "Edit task");
            return "tasks/form";
        }
        service.update(id, task);
        redirect.addFlashAttribute("successMessage", "Task updated successfully.");
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        service.delete(id);
        redirect.addFlashAttribute("successMessage", "Task deleted successfully.");
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/status")
    public String updateStatus(@PathVariable Long id,
                               @RequestParam TaskStatus status,
                               RedirectAttributes redirect) {
        Task task = service.findById(id);
        task.setStatus(status);
        service.save(task);
        redirect.addFlashAttribute("successMessage", "Task status updated.");
        return "redirect:/";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String handleNotFound(IllegalArgumentException ex, Model model) {
        model.addAttribute("message", ex.getMessage());
        return "error/404";
    }
}
