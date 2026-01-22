import java.time.Instant;
import java.util.UUID;

public class User {

    private final String id;
    private final String name;
    private final String email;
    private final Role role;
    private final Instant createdAt;
    private final boolean active;

    private User(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.email = builder.email;
        this.role = builder.role;
        this.createdAt = builder.createdAt;
        this.active = builder.active;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Role getRole() {
        return role;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public boolean isActive() {
        return active;
    }

    public static class Builder {
        private String id = UUID.randomUUID().toString();
        private String name;
        private String email;
        private Role role;
        private Instant createdAt = Instant.now();
        private boolean active = true;

        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder role(Role role) {
            this.role = role;
            return this;
        }

        public Builder createdAt(Instant createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder active(boolean active) {
            this.active = active;
            return this;
        }

        public User build() {
            if (name == null || email == null || role == null) {
                throw new IllegalStateException("Name, Email, and Role are required");
            }
            return new User(this);
        }
    }

    public User deactivate() {
        return new Builder()
                .name(this.name)
                .email(this.email)
                .role(this.role)
                .createdAt(this.createdAt)
                .active(false)
                .build();
    }

    public User updateNameAndRole(String newName, Role newRole) {
        return new Builder()
                .name(newName != null ? newName : this.name)
                .email(this.email)
                .role(newRole != null ? newRole : this.role)
                .createdAt(this.createdAt)
                .active(this.active)
                .build();
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", role=" + role +
                ", active=" + active +
                '}';
    }
}