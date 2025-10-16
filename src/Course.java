import java.util.ArrayList;

public class Course implements Reportable {
    private String code;
    private String title;
    private int creditHours;
    private Professor professor;
    private ArrayList<Student> enrolledStudents;

    public Course(String code, String title, int creditHours) {
        this.code = code;
        this.title = title;
        this.creditHours = creditHours;
        this.enrolledStudents = new ArrayList<>();
    }
    public String getCode() {
        return code;
    }
    public void assignProfessor(Professor prof) {
        this.professor = prof;
        prof.addCourse(this);
    }

    public void enrollStudent(Student s) {
        enrolledStudents.add(s);
        s.registerCourse(this);
    }

    public String getTitle() {
        return title;
    }
    public int getCreditHours() { return creditHours; }

    @Override
    public void generateReport() {
        System.out.println("=== Report for Course: " + title + " ===");
        System.out.println("Professor: " + (professor != null ? professor.getName() : "N/A"));
        System.out.println("Enrolled Students:");
        for (Student s : enrolledStudents) {
            System.out.println("- " + s.getName());
        }
        System.out.println("=======================================");
    }
}
