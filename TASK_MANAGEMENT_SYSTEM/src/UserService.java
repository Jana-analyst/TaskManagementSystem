import java.util.Comparator;
import java.util.List;

public class UserService {

    private final UserStoreInMemory repo = new UserStoreInMemory();

    public User createUser(String name, String email, Role role) {

        if (repo.emailExists(email)) {
            throw new RuntimeException("Email already exists: " + email);
        }

        User user = new User.Builder()
                .name(name)
                .email(email)
                .role(role)
                .build();

        return repo.save(user);
    }

    public List<User> listUsers() {
        return repo.findAll();
    }

    public List<User> listUsersSorted(String sortBy) {

        List<User> users = repo.findAll();

        Comparator<User> comparator = switch (sortBy.toLowerCase()) {
            case "name" -> Comparator.comparing(User::getName);
            case "email" -> Comparator.comparing(User::getEmail);
            case "role" -> Comparator.comparing(User::getRole);
            default -> Comparator.comparing(User::getName);
        };

        users.sort(comparator);
        return users;
    }

    public User viewUserById(String id) {
        return repo.findById(id);
    }

    public User viewUserByEmail(String email) {
        return repo.findByEmail(email);
    }

    public User updateUser(String id, String newName, Role newRole) {

        User user = repo.findById(id);
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        User updatedUser = user.updateNameAndRole(newName, newRole);
        return repo.save(updatedUser);
    }

    public void deleteUser(String email) {


        User user = repo.findByEmail(email);
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        User deactivatedUser = user.deactivate();
        repo.save(deactivatedUser);
    }

}