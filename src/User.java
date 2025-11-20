import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String name;
    private String role; // student/staff/admin
    private String pin;

    public User(String id, String name, String role, String pin) {
        this.id = id.trim();
        this.name = name.trim();
        this.role = role.trim();
        this.pin = pin.trim();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getRole() { return role; }
    public String getPin() { return pin; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + role;
    }
}
