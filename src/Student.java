import java.util.*;

public class Student extends Person implements Gradable {
    private int year;
    private ArrayList<Course> registeredCourses;
    private HashMap<Course, Double> courseGrades; // course -> grade
    public Student(int id, String name, String email, int year) {
        super(id, name, email);
        this.year = year;
        this.registeredCourses = new ArrayList<>();
        this.courseGrades = new HashMap<>();
    }
    public void registerCourse(Course course) {
        registeredCourses.add(course);
    }
    public void addGrade(Course course, double grade) {
        if (registeredCourses.contains(course)) {
            courseGrades.put(course, grade);
        } else {
            System.out.println("Student not enrolled in this course!");
        }
    }

    @Override
    public double calculateGPA() {
        double totalPoints = 0;
        int totalHours = 0;

        for (Map.Entry<Course, Double> entry : courseGrades.entrySet()) {
            Course c = entry.getKey();
            double grade = entry.getValue();
            totalPoints += grade * c.getCreditHours();
            totalHours += c.getCreditHours();
        }

        return totalHours > 0 ? totalPoints / totalHours : 0.0;
    }

    public void displayCourses() {
        System.out.println("Courses of " + getName() + ":");
        for (Course c : registeredCourses) {
            System.out.println("- " + c.getTitle());
        }
    }
}
