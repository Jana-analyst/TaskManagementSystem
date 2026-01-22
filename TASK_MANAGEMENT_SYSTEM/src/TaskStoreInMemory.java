import java.util.*;

public class TaskStoreInMemory {

    private final Map<String, Task> currentTasks = new HashMap<>();
    private final Map<String, List<Task>> taskHistory = new HashMap<>();

    public Task save(Task task) {
        currentTasks.put(task.getId(), task);
        taskHistory.computeIfAbsent(task.getId(), k -> new ArrayList<>()).add(task);
        return task;
    }

    public Task findById(String id) {
        return currentTasks.get(id);
    }

    public List<Task> getHistory(String id) {
        return taskHistory.getOrDefault(id, new ArrayList<>());
    }

    public Collection<Task> findAll() {
        return currentTasks.values();
    }
}