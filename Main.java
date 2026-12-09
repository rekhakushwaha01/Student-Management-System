
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    String course;
    int age;
    String city;

    Student(int rollNo, String name, String course,
            int age, String city) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.age = age;
        this.city = city;
    }

    void display() {
        System.out.println("-------------------------");
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name    : " + name);
        System.out.println("Course  : " + course);
        System.out.println("Age     : " + age);
        System.out.println("City    : " + city);
    }
}

public class StudentManagementSystem {

    static ArrayList<Student> students =
            new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static void addStudent() {
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        if (findStudent(roll) != null) {
            System.out.println("Roll number already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        students.add(
            new Student(roll, name, course, age, city)
        );

        System.out.println("Student Added Successfully!");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No Student Records Found!");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    static Student findStudent(int roll) {
        for (Student s : students) {
            if (s.rollNo == roll) {
                return s;
            }
        }
        return null;
    }

    static void searchStudent() {
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        Student s = findStudent(roll);

        if (s != null) {
            s.display();
        } else {
            System.out.println("Student Not Found!");
        }
    }

    static void updateStudent() {
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        Student s = findStudent(roll);

        if (s != null) {
            System.out.print("Enter New Name: ");
            s.name = sc.nextLine();

            System.out.print("Enter New Course: ");
            s.course = sc.nextLine();

            System.out.print("Enter New Age: ");
            s.age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New City: ");
            s.city = sc.nextLine();

            System.out.println("Student Updated Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }

    static void deleteStudent() {
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        Student s = findStudent(roll);

        if (s != null) {
            students.remove(s);
            System.out.println("Student Deleted Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
