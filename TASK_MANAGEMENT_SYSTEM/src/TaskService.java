import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TaskService {

    private final TaskStoreInMemory taskRepo = new TaskStoreInMemory();
    private final ActivityStoreInMemory activityRepo = new ActivityStoreInMemory();

    public Task createTask(String title, String description, String creatorUserId) {

        Task task = new Task.Builder()
                .title(title)
                .description(description)
                .createdByUserId(creatorUserId)
                .build();

        Task savedTask = taskRepo.save(task);

        ActivityEvent event = new ActivityEvent(
                savedTask.getId(),
                ActivityType.TASK_CREATED,
                creatorUserId,
                "Task created: " + title
        );
        activityRepo.save(event);

        return savedTask;
    }

    public Task assignTask(String taskId, String assigneeUserId, String performedByUserId) {
        Task task = taskRepo.findById(taskId);
        if (task == null) {
            throw new RuntimeException("Task not found");
        }

        Task updatedTask = new Task.Builder()
                .id(task.getId())
                .version(task.getVersion() + 1)
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(task.getPriority())
                .createdByUserId(task.getCreatedByUserId())
                .assignedToUserId(assigneeUserId)
                .dueDate(task.getDueDate())
                .tags(task.getTags())
                .comments(task.getComments())
                .createdAt(task.getCreatedAt())
                .updatedAt(Instant.now())
                .build();

        Task savedTask = taskRepo.save(updatedTask);

        String details = assigneeUserId != null
                ? "Assigned to user: " + assigneeUserId
                : "Unassigned task";
        ActivityEvent event = new ActivityEvent(
                savedTask.getId(),
                ActivityType.ASSIGNEE_CHANGED,
                performedByUserId,
                details
        );
        activityRepo.save(event);

        return savedTask;
    }

    public Task updateStatus(String taskId, TaskStatus newStatus, String performedByUserId) {

        Task task = taskRepo.findById(taskId);
        if (task == null) {
            throw new RuntimeException("Task not found");
        }

        if (!task.getStatus().canTransitionTo(newStatus)) {
            throw new RuntimeException("Invalid status transition from " +
                    task.getStatus() + " to " + newStatus);
        }

        Task updatedTask = new Task.Builder()
                .id(task.getId())
                .version(task.getVersion() + 1)
                .title(task.getTitle())
                .description(task.getDescription())
                .status(newStatus)
                .priority(task.getPriority())
                .createdByUserId(task.getCreatedByUserId())
                .assignedToUserId(task.getAssignedToUserId())
                .dueDate(task.getDueDate())
                .tags(task.getTags())
                .comments(task.getComments())
                .createdAt(task.getCreatedAt())
                .updatedAt(Instant.now())
                .build();

        Task savedTask = taskRepo.save(updatedTask);

        ActivityEvent event = new ActivityEvent(
                savedTask.getId(),
                ActivityType.STATUS_CHANGED,
                performedByUserId,
                "Status changed from " + task.getStatus() + " to " + newStatus
        );
        activityRepo.save(event);

        return savedTask;
    }

    public Task updatePriority(String taskId, TaskPriority newPriority, String performedByUserId) {

        Task task = taskRepo.findById(taskId);
        if (task == null) {
            throw new RuntimeException("Task not found");
        }

        Task updatedTask = new Task.Builder()
                .id(task.getId())
                .version(task.getVersion() + 1)
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(newPriority)
                .createdByUserId(task.getCreatedByUserId())
                .assignedToUserId(task.getAssignedToUserId())
                .dueDate(task.getDueDate())
                .tags(task.getTags())
                .comments(task.getComments())
                .createdAt(task.getCreatedAt())
                .updatedAt(Instant.now())
                .build();

        Task savedTask = taskRepo.save(updatedTask);

        ActivityEvent event = new ActivityEvent(
                savedTask.getId(),
                ActivityType.PRIORITY_CHANGED,
                performedByUserId,
                "Priority changed from " + task.getPriority() + " to " + newPriority
        );
        activityRepo.save(event);

        return savedTask;
    }

    public Task updateDueDate(String taskId, LocalDate newDueDate, String performedByUserId) {

        Task task = taskRepo.findById(taskId);
        if (task == null) {
            throw new RuntimeException("Task not found");
        }

        Task updatedTask = new Task.Builder()
                .id(task.getId())
                .version(task.getVersion() + 1)
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(task.getPriority())
                .createdByUserId(task.getCreatedByUserId())
                .assignedToUserId(task.getAssignedToUserId())
                .dueDate(newDueDate)
                .tags(task.getTags())
                .comments(task.getComments())
                .createdAt(task.getCreatedAt())
                .updatedAt(Instant.now())
                .build();

        Task savedTask = taskRepo.save(updatedTask);

        String details = newDueDate != null
                ? "Due date set to " + newDueDate
                : "Due date removed";
        ActivityEvent event = new ActivityEvent(
                savedTask.getId(),
                ActivityType.DUE_DATE_CHANGED,
                performedByUserId,
                details
        );
        activityRepo.save(event);

        return savedTask;
    }

    public Task addComment(String taskId, String author, String text) {

        Task task = taskRepo.findById(taskId);
        if (task == null) {
            throw new RuntimeException("Task not found");
        }

        Comment newComment = new Comment(author, text);
        List<Comment> updatedComments = new ArrayList<>(task.getComments());
        updatedComments.add(newComment);

        Task updatedTask = new Task.Builder()
                .id(task.getId())
                .version(task.getVersion() + 1)
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(task.getPriority())
                .createdByUserId(task.getCreatedByUserId())
                .assignedToUserId(task.getAssignedToUserId())
                .dueDate(task.getDueDate())
                .tags(task.getTags())
                .comments(updatedComments)
                .createdAt(task.getCreatedAt())
                .updatedAt(Instant.now())
                .build();

        Task savedTask = taskRepo.save(updatedTask);
        ActivityEvent event = new ActivityEvent(
                savedTask.getId(),
                ActivityType.COMMENT_ADDED,
                author,
                "Comment added: " + text
        );
        activityRepo.save(event);

        return savedTask;
    }

    public Task viewTask(String id) {
        return taskRepo.findById(id);
    }

    public void showHistory(String id) {

        List<Task> history = taskRepo.getHistory(id);
        if (history.isEmpty()) {
            System.out.println("No history found for task: " + id);
            return;
        }

        System.out.println("TASK HISTORY");
        for (int i = history.size() - 1; i >= 0; i--) {
            Task version = history.get(i);
            System.out.println("\nVersion " + version.getVersion() + " - " + version.getUpdatedAt());
            System.out.println(version);

            if (i > 0) {
                Task previous = history.get(i - 1);
                System.out.println("Changes:");
                if (!version.getStatus().equals(previous.getStatus())) {
                    System.out.println("  Status: " + previous.getStatus() + " : " + version.getStatus());
                }
                if (!version.getPriority().equals(previous.getPriority())) {
                    System.out.println("  Priority: " + previous.getPriority() + " : " + version.getPriority());
                }
                if ((version.getAssignedToUserId() == null && previous.getAssignedToUserId() != null) ||
                        (version.getAssignedToUserId() != null && !version.getAssignedToUserId().equals(previous.getAssignedToUserId()))) {
                    System.out.println("  Assignee: " + previous.getAssignedToUserId() + " :" + version.getAssignedToUserId());
                }
            }
        }
    }

    public void showActivityLog(String taskId) {

        List<ActivityEvent> activities = activityRepo.findByTaskId(taskId);
        if (activities.isEmpty()) {
            System.out.println("No activities found for task: " + taskId);
            return;
        }

        System.out.println("\nACTIVITY LOG");
        activities.forEach(System.out::println);
    }

}