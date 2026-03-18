
package repository;

import java.util.ArrayList;
import java.util.List;
import model.Task;

public class TaskRepository {
    private List<Task> tasks;
    public TaskRepository() { tasks = new ArrayList<>(); }
    public void save(Task task) { tasks.add(task); }
    public List<Task> findAll() { return tasks; }
    public Task findById(int id) {
        for (Task task : tasks) if (task.getId() == id) return task;
        return null;
    }
    public boolean delete(int id) {
        Task task = findById(id);
        if (task != null) { tasks.remove(task); return true; }
        return false;
    }
}
