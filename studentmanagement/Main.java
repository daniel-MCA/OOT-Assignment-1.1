package studentmanagement;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        School school = new School(
                1,
                "School of Computer Science",
                "Goa"
        );

        Discipline discipline = new Discipline(
                101,
                "Computer Science",
                "Discipline of Computer Science",
                school
        );

        Faculty faculty1 = new Faculty(
                201,
                "Dr. Sharma",
                "sharma@college.edu",
                "9876543210",
                discipline
        );

        Faculty faculty2 = new Faculty(
                202,
                "Dr. Patil",
                "patil@college.edu",
                "9876543211",
                discipline
        );

        Faculty faculty3 = new Faculty(
                203,
                "Dr. Rao",
                "rao@college.edu",
                "9876543212",
                discipline
        );

        Subject subject1 = new Subject(
                301,
                "Object Oriented Technology",
                4,
                faculty1
        );

        Subject subject2 = new Subject(
                302,
                "Computer Networks",
                4,
                faculty2
        );

        Subject subject3 = new Subject(
                303,
                "Operating Systems",
                4,
                faculty3
        );

        Program program = new Program(
                401,
                "Master of Computer Applications",
                "Postgraduate",
                "2 Years",
                discipline
        );

        program.addSubject(subject1);
        program.addSubject(subject2);
        program.addSubject(subject3);

        StudentManagementSystem system = new StudentManagementSystem();

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\n===== ADD STUDENT =====");

                    System.out.print("Enter Student ID: ");
                    int studentId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = scanner.nextLine();

                    System.out.print("Enter Enrollment Date: ");
                    String enrollDate = scanner.nextLine();

                    Student student = new Student(
                            studentId,
                            name,
                            email,
                            phone,
                            enrollDate,
                            discipline,
                            program
                    );

                    system.addStudent(student);

                    break;

                case 2:

                    System.out.println("\n===== REMOVE STUDENT =====");

                    System.out.print("Enter Student ID: ");
                    int removeId = scanner.nextInt();

                    system.removeStudent(removeId);

                    break;

                case 3:

                    System.out.println("\n===== SEARCH STUDENT =====");

                    System.out.print("Enter Student ID: ");
                    int searchId = scanner.nextInt();

                    Student foundStudent = system.searchStudent(searchId);

                    if (foundStudent != null) {
                        foundStudent.displayDetails();
                    } else {
                        System.out.println("Student not found.");
                    }

                    break;

                case 4:

                    System.out.println("\n===== UPDATE STUDENT =====");

                    System.out.print("Enter Student ID: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = scanner.nextLine();

                    System.out.print("Enter New Email: ");
                    String newEmail = scanner.nextLine();

                    System.out.print("Enter New Phone: ");
                    String newPhone = scanner.nextLine();

                    system.updateStudent(
                            updateId,
                            newName,
                            newEmail,
                            newPhone
                    );

                    break;

                case 5:

                    System.out.println("\n===== ALL STUDENTS =====");

                    system.displayStudents();

                    break;

                case 6:

                    System.out.println("Exiting Student Management System.");

                    break;

                default:

                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);

        scanner.close();
    }
}