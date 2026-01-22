import java.util.*;

public class ActivityStoreInMemory {

    private final List<ActivityEvent> activities = new ArrayList<>();

    public ActivityEvent save(ActivityEvent event) {
        activities.add(event);
        return event;
    }

    public List<ActivityEvent> findByTaskId(String taskId) {
        return activities.stream()
                .filter(e -> e.getTaskId().equals(taskId))
                .toList();
    }

    public List<ActivityEvent> findAll() {
        return new ArrayList<>(activities);
    }
}