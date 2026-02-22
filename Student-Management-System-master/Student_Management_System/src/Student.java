
public class Student {

    private String name;
    private String id;

    // Constructor
    public Student(String name, String id) {
        this.name = name.trim();
        this.id = id.trim();
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    // Optional: Setter (for future update feature)
    public void setName(String name) {
        this.name = name.trim();
    }

    public void setId(String id) {
        this.id = id.trim();
    }

    // Display student details
    @Override
    public String toString() {
        return "Name: " + name + " | ID: " + id;
    }
}