import java.util.*;

public class UserStoreInMemory {

    private final Map<String, User> usersById = new HashMap<>();
    private final Map<String, User> usersByEmail = new HashMap<>();

    public User save(User user) {
        usersById.put(user.getId(), user);
        usersByEmail.put(user.getEmail(), user);
        return user;
    }

    public User findById(String id) {
        return usersById.get(id);
    }

    public User findByEmail(String email) {
        return usersByEmail.get(email);
    }

    public List<User> findAll() {
        return new ArrayList<>(usersById.values());
    }

    public boolean emailExists(String email) {
        return usersByEmail.containsKey(email);
    }
}