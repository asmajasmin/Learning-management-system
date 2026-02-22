
import java.awt.CardLayout;
import java.awt.Font;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class GUI extends JFrame {

    private JTextField nameField, idField, courseField;
    private JTextArea detailsArea;

    private ArrayList<Course> courses = new ArrayList<>();
    private ArrayList<Student> students = new ArrayList<>();

    private CardLayout layout = new CardLayout();
    private JPanel deck = new JPanel(layout);
    private JPanel mainPanel = new JPanel(null);
    private JPanel detailsPanel = new JPanel(null);

    public GUI() {

        deck.add(mainPanel, "main");
        deck.add(detailsPanel, "details");

        createMainPanel();
        createDetailsPanel();

        this.add(deck);
        this.setSize(500, 340);
        this.setVisible(true);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setTitle("Student Management System");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void createMainPanel() {

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(10, 10, 100, 20);
        nameLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        mainPanel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(80, 10, 150, 25);
        mainPanel.add(nameField);

        JLabel idLabel = new JLabel("ID:");
        idLabel.setBounds(10, 40, 100, 20);
        idLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        mainPanel.add(idLabel);

        idField = new JTextField();
        idField.setBounds(80, 40, 150, 25);
        mainPanel.add(idField);

        JButton createStudentBtn = new JButton("Create Student");
        createStudentBtn.setBounds(250, 25, 170, 30);
        mainPanel.add(createStudentBtn);

        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setBounds(125, 100, 100, 20);
        courseLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        mainPanel.add(courseLabel);

        courseField = new JTextField();
        courseField.setBounds(225, 100, 150, 25);
        mainPanel.add(courseField);

        JButton createCourseBtn = new JButton("Create Course");
        createCourseBtn.setBounds(125, 140, 250, 30);
        mainPanel.add(createCourseBtn);

        JButton addToCourseBtn = new JButton("Add Student To Course");
        addToCourseBtn.setBounds(125, 175, 250, 30);
        mainPanel.add(addToCourseBtn);

        JButton printBtn = new JButton("Print Course Details");
        printBtn.setBounds(125, 210, 250, 30);
        mainPanel.add(printBtn);

		JButton searchBtn = new JButton("Search Student");
		searchBtn.setBounds(125, 245, 250, 30);
		mainPanel.add(searchBtn);

		searchBtn.addActionListener(e -> searchStudent());

        // ---------------- BUTTON LOGIC ----------------

        createStudentBtn.addActionListener(e -> createStudent());
        createCourseBtn.addActionListener(e -> createCourse());
        addToCourseBtn.addActionListener(e -> addStudentToCourse());
        printBtn.addActionListener(e -> printCourseDetails());
    }

    private void createDetailsPanel() {

        detailsArea = new JTextArea();
        detailsArea.setBounds(10, 10, 470, 200);
        detailsArea.setEditable(false);
        detailsPanel.add(detailsArea);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(180, 220, 120, 30);
        detailsPanel.add(backBtn);

        backBtn.addActionListener(e -> layout.show(deck, "main"));
    }

    // ---------------- LOGIC METHODS ----------------

    private void createStudent() {

        String name = nameField.getText().trim();
        String id = idField.getText().trim();

        if (name.isEmpty() || id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and ID cannot be empty!");
            return;
        }

        for (Student s : students) {
            if (s.getId().equals(id)) {
                JOptionPane.showMessageDialog(this, "Student with this ID already exists!");
                return;
            }
        }

        students.add(new Student(name, id));
        JOptionPane.showMessageDialog(this, "Student created successfully!");

        nameField.setText("");
        idField.setText("");
    }

    private void createCourse() {

        String title = courseField.getText().trim();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Course name cannot be empty!");
            return;
        }

        for (Course c : courses) {
            if (c.getTitle().equalsIgnoreCase(title)) {
                JOptionPane.showMessageDialog(this, "Course already exists!");
                return;
            }
        }

        courses.add(new Course(title));
        JOptionPane.showMessageDialog(this, "Course created successfully!");

        courseField.setText("");
    }

	private void searchStudent() {

    String id = idField.getText().trim();

    if (id.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Enter Student ID to search!");
        return;
    }

    for (Student s : students) {
        if (s.getId().equals(id)) {
            JOptionPane.showMessageDialog(this,
                    "Student Found!\n\nName: " + s.getName() +
                    "\nID: " + s.getId());
            return;
        }
    }

    JOptionPane.showMessageDialog(this, "Student not found!");
}
    private void addStudentToCourse() {

        String title = courseField.getText().trim();
        String id = idField.getText().trim();

        if (title.isEmpty() || id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Course and Student ID required!");
            return;
        }

        Course selectedCourse = null;
        for (Course c : courses) {
            if (c.getTitle().equalsIgnoreCase(title)) {
                selectedCourse = c;
                break;
            }
        }

        if (selectedCourse == null) {
            JOptionPane.showMessageDialog(this, "Course not found!");
            return;
        }

        Student selectedStudent = null;
        for (Student s : students) {
            if (s.getId().equals(id)) {
                selectedStudent = s;
                break;
            }
        }

        if (selectedStudent == null) {
            JOptionPane.showMessageDialog(this, "Student not found!");
            return;
        }

        boolean added = selectedCourse.addStudent(selectedStudent);

        if (!added) {
            JOptionPane.showMessageDialog(this, "Student already enrolled in course!");
        } else {
            JOptionPane.showMessageDialog(this, "Student added to course!");
        }
    }

    private void printCourseDetails() {

        String title = courseField.getText().trim();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter course name!");
            return;
        }

        for (Course c : courses) {
            if (c.getTitle().equalsIgnoreCase(title)) {
                detailsArea.setText(c.printDetails());
                layout.show(deck, "details");
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Course not found!");
    }
}