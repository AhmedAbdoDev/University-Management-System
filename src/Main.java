import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        University uni = new University();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=========================");
            System.out.println("   University System");
            System.out.println("=========================");
            System.out.println("1. Add Student");
            System.out.println("2. Add Professor");
            System.out.println("3. Add Course");
            System.out.println("4. Register Student in Course");
            System.out.println("5. Assign Professor to Course");
            System.out.println("6. Enter Grade");
            System.out.println("7. Generate Course Report");
            System.out.println("8. Show Student GPA");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Year: ");
                    int year = sc.nextInt();

                    Student s = new Student(id, name, email, year);
                    uni.addStudent(s);
                    System.out.println("✅ Student added successfully!");
                }

                case 2 -> {
                    System.out.print("Enter Professor ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    Professor p = new Professor(id, name, email, dept);
                    uni.addProfessor(p);
                    System.out.println("✅ Professor added successfully!");
                }

                case 3 -> {
                    System.out.print("Enter Course Code: ");
                    String code = sc.nextLine();
                    System.out.print("Enter Course Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Credit Hours: ");
                    int hours = sc.nextInt();

                    Course c = new Course(code, title, hours);
                    uni.addCourse(c);
                    System.out.println("✅ Course added successfully!");
                }

                case 4 -> {
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Course Code: ");
                    String ccode = sc.nextLine();

                    Student student = uni.findStudentById(sid);
                    Course course = uni.findCourseByCode(ccode);

                    if (student != null && course != null) {
                        course.enrollStudent(student);
                        System.out.println("✅ Student registered successfully!");
                    } else {
                        System.out.println("❌ Invalid student or course.");
                    }
                }

                case 5 -> {
                    System.out.print("Enter Professor ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Course Code: ");
                    String ccode = sc.nextLine();

                    Professor prof = uni.findProfessorById(pid);
                    Course course = uni.findCourseByCode(ccode);

                    if (prof != null && course != null) {
                        course.assignProfessor(prof);
                        System.out.println("✅ Professor assigned successfully!");
                    } else {
                        System.out.println("❌ Invalid professor or course.");
                    }
                }

                case 6 -> {
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Course Code: ");
                    String ccode = sc.nextLine();
                    System.out.print("Enter Grade (0.0 - 4.0): ");
                    double grade = sc.nextDouble();

                    Student s = uni.findStudentById(sid);
                    Course c = uni.findCourseByCode(ccode);

                    if (s != null && c != null) {
                        s.addGrade(c, grade);
                        System.out.println("✅ Grade added successfully!");
                    } else {
                        System.out.println("❌ Invalid student or course.");
                    }
                }

                case 7 -> {
                    System.out.print("Enter Course Code: ");
                    String ccode = sc.nextLine();
                    Course c = uni.findCourseByCode(ccode);
                    if (c != null) c.generateReport();
                    else System.out.println("❌ Course not found.");
                }

                case 8 -> {
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();
                    Student s = uni.findStudentById(sid);
                    if (s != null)
                        System.out.println("🎓 GPA of " + s.getName() + " = " + s.calculateGPA());
                    else
                        System.out.println("❌ Student not found.");
                }

                case 9 -> {
                    System.out.println("👋 Exiting system...");
                    sc.close();
                    return;
                }

                default -> System.out.println("❌ Invalid option, try again.");
            }
        }
    }
}
