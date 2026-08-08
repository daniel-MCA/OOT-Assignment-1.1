package studentmanagement;

public class Student {

    int studentId;
    String name;
    String email;
    String phone;
    String enrollDate;
    Discipline discipline;
    Program program;

    Student(int studentId, String name, String email, String phone,
            String enrollDate, Discipline discipline, Program program) {

        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.enrollDate = enrollDate;
        this.discipline = discipline;
        this.program = program;
    }

    void displayDetails() {

        System.out.println("\n===== STUDENT DETAILS =====");
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Enrollment Date: " + enrollDate);
        System.out.println("School: " + discipline.school.name);
        System.out.println("Discipline: " + discipline.name);
        System.out.println("Program: " + program.name);

        System.out.println("\nSubjects and Faculty:");

        for (Subject subject : program.subjects) {

            System.out.println("Subject: " + subject.name);
            System.out.println("Credits: " + subject.credits);
            System.out.println("Faculty: " + subject.faculty.name);
            System.out.println("Faculty Email: " + subject.faculty.email);
            System.out.println();
        }
    }
}