import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== TASK MANAGEMENT SYSTEM ===");
            System.out.println("1. User Management");
            System.out.println("2. Task Management");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> new UserCL().start();
                case 2 -> new TaskCL().start();
                case 3 -> {
                    System.out.println("Exiting system. Goodbye!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}