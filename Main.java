import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while(true) {
            
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter your choice : ");

            int choice = sc.nextInt();

            switch(choice) {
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
                    deleteStudent();
                    break;
                
                case 5:
                    System.out.println("Program Ended");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    static void addStudent() {
        System.out.print("Enter Student ID : ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Student Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Student Age : ");
        int age = sc.nextInt();

        System.out.print("Enter Student Marks : ");
        double marks = sc.nextDouble();

        Student s = new Student(id, name, age, marks);

        students.add(s);
        System.out.println("Student Added Successfully");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No Student Available");
            return;
        }
        for (Student s : students) {
            s.display();
            System.out.println();
        }
    }

    static void searchStudent() {
        System.out.println("Enter Student ID to search : ");
        int id = sc.nextInt();

        for (Student s : students) {
            if (s.id == id) {
                s.display();
                return;
            }
        }
        System.out.println("Student Not Found");
    }

    static void deleteStudent() {
        System.out.print("Enter Student ID to delete : ");
        int id = sc.nextInt();
        for (Student s : students) {
            if (s.id == id) {
                students.remove(s);
                System.out.println("Student Deleted Successfully");
                return;
            }
        }
        System.out.println("Student Not Found");
    }

}