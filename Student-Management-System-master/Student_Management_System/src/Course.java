import java.util.ArrayList;

public class Course {

    private String title;
    private ArrayList<Student> students;

    // Constructor
    public Course(String title) {
        this.title = title.trim();
        this.students = new ArrayList<>();
    }

    // Add student to course (with duplicate check)
    public boolean addStudent(Student student) {

        for (Student s : students) {
            if (s.getId().equals(student.getId())) {
                return false; // student already exists
            }
        }

        students.add(student);
        return true;
    }

    // Print course details
    public String printDetails() {

        if (students.isEmpty()) {
            return "Course: " + title + "\nNo students enrolled yet.";
        }

        StringBuilder details = new StringBuilder();
        details.append("Course: ").append(title).append("\n");
        details.append("Enrolled Students:\n");
        details.append("--------------------------------------------------\n");

        for (Student student : students) {
            details.append(student.toString()).append("\n");
        }

        details.append("--------------------------------------------------\n");
        details.append("Total Students: ").append(students.size());

        return details.toString();
    }

    public String getTitle() {
        return title;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }
}