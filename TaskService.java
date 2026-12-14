import java.util.HashMap;
import java.util.Map;

public class TaskService {

    // Store tasks in memory using their unique IDs
    private final Map<String, Task> tasks = new HashMap<>();

    // Add a new task
    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }

        if (tasks.containsKey(task.getTaskId())) {
            throw new IllegalArgumentException("Task ID already exists");
        }

        tasks.put(task.getTaskId(), task);
    }

    // Delete a task using its ID
    public void deleteTask(String taskId) {
        if (tasks.remove(taskId) == null) {
            throw new IllegalArgumentException("Task ID not found");
        }
    }

    // Update a task's name
    public void updateName(String taskId, String name) {
        getTask(taskId).setName(name);
    }

    // Update a task's description
    public void updateDescription(String taskId, String description) {
        getTask(taskId).setDescription(description);
    }

    // Retrieve a task using its ID
    public Task getTask(String taskId) {
        Task task = tasks.get(taskId);

        if (task == null) {
            throw new IllegalArgumentException("Task ID not found");
        }

        return task;
    }
}