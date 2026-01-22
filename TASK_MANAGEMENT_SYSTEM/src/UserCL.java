import java.util.List;
import java.util.Scanner;

public class UserCL {

    private final UserService service = new UserService();
    private final Scanner sc = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\nUSER MANAGEMENT");
            System.out.println("1. Create User");
            System.out.println("2. Update User");
            System.out.println("3. Delete User");
            System.out.println("4. List Users");
            System.out.println("5. Back");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1 -> createUser();
                    case 2 -> updateUser();
                    case 3 -> deleteUser();
                    case 4 -> listUsers();
                    case 5 -> {
                        return;
                    }
                    default -> System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void createUser() {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Role (DEVELOPER / MANAGER / ADMIN): ");
        String roleInput = sc.nextLine().toUpperCase();

        Role role = Role.valueOf(roleInput);

        User user = service.createUser(name, email, role);
        System.out.println("User Created Successfully!");
        System.out.println("User ID: " + user.getId());
        System.out.println(user);
    }

    private void listUsers() {
        System.out.print("Sort by (name/email/role): ");
        String sortBy = sc.nextLine();

        List<User> users = sortBy.isEmpty() ? service.listUsers() : service.listUsersSorted(sortBy);

        if (users.isEmpty()) {
            System.out.println("No users available.");
        } else {
            System.out.println("All Users " + users.size() + ") ");
            for (User user : users) {
                System.out.println(user);
            }
        }
    }



    private void updateUser() {
        System.out.print("Enter User ID: ");
        String id = sc.nextLine();

        System.out.print("New Name : ");
        String newName = sc.nextLine();
        if (newName.isEmpty()) {
            newName = null;
        }

        System.out.print("New Role (DEVELOPER/MANAGER/ADMIN): ");
        String roleInput = sc.nextLine();
        Role newRole = null;
        if (!roleInput.isEmpty()) {
            newRole = Role.valueOf(roleInput.toUpperCase());
        }

        User updatedUser = service.updateUser(id, newName, newRole);
        System.out.println("User Updated Successfully!");
        System.out.println(updatedUser);
    }

    private void deleteUser() {
        System.out.print("Enter User Email: ");
        String email = sc.nextLine();

        // Check for active tasks before deletion
        User user = service.viewUserByEmail(email);
        if (user == null) {
            System.out.println("User not found");
            return;
        }
        service.deleteUser(email);
        System.out.println("User Deleted Successfully");
    }
}