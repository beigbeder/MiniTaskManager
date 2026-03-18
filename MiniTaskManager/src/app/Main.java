
package app;

import java.util.List;
import model.Task;
import repository.TaskRepository;
import service.TaskService;
import util.InputUtil;

public class Main {
    public static void main(String[] args) {
        TaskRepository repository = new TaskRepository();
        TaskService service = new TaskService(repository);
        boolean exit = false;
        while (!exit) {
            showMenu();
            int option = InputUtil.readInt("Choose option: ");
            switch (option) {
                case 1: createTask(service); break;
                case 2: listTasks(service); break;
                case 3: completeTask(service); break;
                case 4: deleteTask(service); break;
                case 0: exit = true; System.out.println("Exiting program..."); break;
                default: System.out.println("Invalid option.");
            }
        }
    }
    private static void showMenu() {
        System.out.println("\n--- MiniTaskManager ---");
        System.out.println("1. Create Task");
        System.out.println("2. List Tasks");
        System.out.println("3. Complete Task");
        System.out.println("4. Delete Task");
        System.out.println("0. Exit");
    }
    private static void createTask(TaskService service) {
        String title = InputUtil.readString("Title: ");
        String description = InputUtil.readString("Description: ");
        service.createTask(title, description);
        System.out.println("Task created successfully.");
    }
    private static void listTasks(TaskService service) {
        List<Task> tasks = service.listTasks();
        if (tasks.isEmpty()) System.out.println("No tasks available.");
        else for (Task task : tasks) System.out.println(task);
    }
    private static void completeTask(TaskService service) {
        int id = InputUtil.readInt("Task ID to complete: ");
        if (service.completeTask(id)) System.out.println("Task completed.");
        else System.out.println("Task not found.");
    }
    private static void deleteTask(TaskService service) {
        int id = InputUtil.readInt("Task ID to delete: ");
        if (service.deleteTask(id)) System.out.println("Task deleted.");
        else System.out.println("Task not found.");
    }
}
