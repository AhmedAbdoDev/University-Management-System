import java.util.ArrayList;

public class Professor extends Person {
    private String department;
    private ArrayList<Course> taughtCourses;

    public Professor(int id, String name, String email, String department) {
        super(id, name, email);
        this.department = department;
        this.taughtCourses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        taughtCourses.add(course);
    }
}