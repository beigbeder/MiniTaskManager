
package service;

import java.util.List;
import model.Task;
import repository.TaskRepository;

public class TaskService {
    private TaskRepository repository;
    private int idCounter = 1;
    public TaskService(TaskRepository repository) { this.repository = repository; }
    public void createTask(String title, String description) {
        Task task = new Task(idCounter++, title, description);
        repository.save(task);
    }
    public List<Task> listTasks() { return repository.findAll(); }
    public boolean completeTask(int id) {
        Task task = repository.findById(id);
        if (task != null) { task.markAsCompleted(); return true; }
        return false;
    }
    public boolean deleteTask(int id) { return repository.delete(id); }
}
