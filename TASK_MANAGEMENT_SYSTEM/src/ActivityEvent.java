import java.time.Instant;
import java.util.UUID;

public class ActivityEvent {

    private final String eventId;
    private final String taskId;
    private final ActivityType activityType;
    private final String performedBy;
    private final Instant timestamp;
    private final String details;

    public ActivityEvent(String taskId, ActivityType activityType, String performedBy, String details) {
        this.eventId = UUID.randomUUID().toString();
        this.taskId = taskId;
        this.activityType = activityType;
        this.performedBy = performedBy;
        this.details = details;
        this.timestamp = Instant.now();
    }

    public String getEventId() {
        return eventId;
    }

    public String getTaskId() {
        return taskId;
    }

    public ActivityType getActivityType() {
        return activityType;
    }

    public String getPerformedBy() {
        return performedBy;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getDetails() {
        return details;
    }

    @Override
    public String toString() {
        return "[" + timestamp + "] " + activityType + " by " + performedBy +
                (details != null && !details.isEmpty() ? " | " + details : "");
    }
}
