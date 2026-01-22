import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class TaskCL {

    private final TaskService service = new TaskService();
    private final Scanner sc = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\nTASK MANAGEMENT");
            System.out.println("1. Create Task");
            System.out.println("2. Assign Task");
            System.out.println("3. Update Status");
            System.out.println("4. Update Priority");
            System.out.println("5. Update Due Date");
            System.out.println("6. Add Comment");
            System.out.println("7. View Task");
            System.out.println("8. View Task History");
            System.out.println("9. View Activity Log");
            System.out.println("10. Back to Main Menu");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            try {
                switch (choice) {
                    case 1 -> createTask();
                    case 2 -> assignTask();
                    case 3 -> updateStatus();
                    case 4 -> updatePriority();
                    case 5 -> updateDueDate();
                    case 6 -> addComment();
                    case 7 -> viewTask();
                    case 8 -> viewHistory();
                    case 9 -> viewActivityLog();
                    case 10 -> {
                        return;
                    }
                    default -> System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void createTask() {
        System.out.print("Title: ");
        String title = sc.nextLine();

        System.out.print("Description: ");
        String desc = sc.nextLine();

        System.out.print("Creator User ID: ");
        String userId = sc.nextLine();

        Task task = service.createTask(title, desc, userId);
        System.out.println("Task Created Successfully!");
        System.out.println(task);
    }

    private void assignTask() {
        System.out.print("Task ID: ");
        String taskId = sc.nextLine();

        System.out.print("Assign To User ID (leave empty to unassign): ");
        String userId = sc.nextLine();
        if (userId.isEmpty()) {
            userId = null;
        }

        System.out.print("Performed By User ID: ");
        String performedBy = sc.nextLine();

        Task task = service.assignTask(taskId, userId, performedBy);
        System.out.println("Task Assignment Updated!");
        System.out.println(task);
    }

    private void updateStatus() {
        System.out.print("Task ID: ");
        String taskId = sc.nextLine();

        System.out.print("New Status (OPEN / IN_PROGRESS / COMPLETED / CANCELLED): ");
        TaskStatus status = TaskStatus.valueOf(sc.nextLine().toUpperCase());

        System.out.print("Performed By User ID: ");
        String performedBy = sc.nextLine();

        Task task = service.updateStatus(taskId, status, performedBy);
        System.out.println("Status Updated Successfully!");
        System.out.println(task);
    }

    private void updatePriority() {
        System.out.print("Task ID: ");
        String taskId = sc.nextLine();

        System.out.print("New Priority (LOW / MEDIUM / HIGH / CRITICAL): ");
        TaskPriority priority = TaskPriority.valueOf(sc.nextLine().toUpperCase());

        System.out.print("Performed By User ID: ");
        String performedBy = sc.nextLine();

        Task task = service.updatePriority(taskId, priority, performedBy);
        System.out.println("Priority Updated Successfully!");
        System.out.println(task);
    }

    private void updateDueDate() {
        System.out.print("Task ID: ");
        String taskId = sc.nextLine();

        System.out.print("New Due Date (YYYY-MM-DD) (leave empty to remove): ");
        String dateInput = sc.nextLine();

        LocalDate dueDate = null;
        if (!dateInput.isEmpty()) {
            try {
                dueDate = LocalDate.parse(dateInput);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Use YYYY-MM-DD");
                return;
            }
        }

        System.out.print("Performed By User ID: ");
        String performedBy = sc.nextLine();

        Task task = service.updateDueDate(taskId, dueDate, performedBy);
        System.out.println("Due Date Updated Successfully!");
        System.out.println(task);
    }

    private void addComment() {
        System.out.print("Task ID: ");
        String taskId = sc.nextLine();

        System.out.print("Author (User ID or Name): ");
        String author = sc.nextLine();

        System.out.print("Comment Text: ");
        String text = sc.nextLine();

        Task task = service.addComment(taskId, author, text);
        System.out.println("Comment Added Successfully!");
        System.out.println("Total comments on this task: " + task.getComments().size());
    }

    private void viewTask() {
        System.out.print("Task ID: ");
        String taskId = sc.nextLine();

        Task task = service.viewTask(taskId);
        if (task == null) {
            System.out.println("Task not found");
            return;
        }

        System.out.println("TASK DETAILS");
        System.out.println(task);

        if (!task.getComments().isEmpty()) {
            System.out.println("COMMENTS");
            task.getComments().forEach(System.out::println);
        }
    }

    private void viewHistory() {
        System.out.print("Task ID: ");
        service.showHistory(sc.nextLine());
    }

    private void viewActivityLog() {
        System.out.print("Task ID: ");
        service.showActivityLog(sc.nextLine());
    }
}