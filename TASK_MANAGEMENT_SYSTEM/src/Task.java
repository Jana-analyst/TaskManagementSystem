import java.time.Instant;
import java.time.LocalDate;
import java.util.*;

public class Task {

    private final String id;
    private final int version;
    private final String title;
    private final String description;
    private final TaskStatus status;
    private final TaskPriority priority;
    private final String createdByUserId;
    private final String assignedToUserId;
    private final LocalDate dueDate;
    private final List<String> tags;
    private final List<Comment> comments;
    private final Instant createdAt;
    private final Instant updatedAt;

    private Task(Builder builder) {
        this.id = builder.id;
        this.version = builder.version;
        this.title = builder.title;
        this.description = builder.description;
        this.status = builder.status;
        this.priority = builder.priority;
        this.createdByUserId = builder.createdByUserId;
        this.assignedToUserId = builder.assignedToUserId;
        this.dueDate = builder.dueDate;
        this.tags = Collections.unmodifiableList(new ArrayList<>(builder.tags));
        this.comments = Collections.unmodifiableList(new ArrayList<>(builder.comments));
        this.createdAt = builder.createdAt;
        this.updatedAt = builder.updatedAt;
    }

    public String getId() {
        return id;
    }

    public int getVersion() {
        return version;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public String getCreatedByUserId() {
        return createdByUserId;
    }

    public String getAssignedToUserId() {
        return assignedToUserId;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public List<String> getTags() {
        return tags;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public static class Builder {
        private String id = UUID.randomUUID().toString();
        private int version = 1;
        private String title;
        private String description;
        private TaskStatus status = TaskStatus.OPEN;
        private TaskPriority priority = TaskPriority.MEDIUM;
        private String createdByUserId;
        private String assignedToUserId;
        private LocalDate dueDate;
        private List<String> tags = new ArrayList<>();
        private List<Comment> comments = new ArrayList<>();
        private Instant createdAt = Instant.now();
        private Instant updatedAt = Instant.now();

        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder version(int version) {
            this.version = version;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder status(TaskStatus status) {
            this.status = status;
            return this;
        }

        public Builder priority(TaskPriority priority) {
            this.priority = priority;
            return this;
        }

        public Builder createdByUserId(String id) {
            this.createdByUserId = id;
            return this;
        }

        public Builder assignedToUserId(String id) {
            this.assignedToUserId = id;
            return this;
        }

        public Builder dueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
            return this;
        }

        public Builder tags(List<String> tags) {
            this.tags = new ArrayList<>(tags);
            return this;
        }

        public Builder comments(List<Comment> comments) {
            this.comments = new ArrayList<>(comments);
            return this;
        }

        public Builder createdAt(Instant createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder updatedAt(Instant updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public Task build() {
            if (title == null || description == null || createdByUserId == null) {
                throw new IllegalStateException("Title, Description, and Creator are required");
            }
            return new Task(this);
        }
    }

    @Override
    public String toString() {
        return "Task{" +
                "id='" + id + '\'' +
                ", version=" + version +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", status=" + status +
                ", priority=" + priority +
                ", createdByUserId='" + createdByUserId + '\'' +
                ", assignedToUserId='" + (assignedToUserId != null ? assignedToUserId : "Unassigned") + '\'' +
                ", dueDate=" + (dueDate != null ? dueDate : "No deadline") +
                ", tags=" + tags +
                ", comments=" + comments.size() + " comment(s)" +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}