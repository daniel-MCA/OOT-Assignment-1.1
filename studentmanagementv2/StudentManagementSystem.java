package studentmanagement;

import java.util.ArrayList;

public class StudentManagementSystem {

    ArrayList<Student> students = new ArrayList<>();

    void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully.");
    }

    void removeStudent(int studentId) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).studentId == studentId) {
                students.remove(i);
                System.out.println("Student removed successfully.");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    Student searchStudent(int studentId) {

        for (Student student : students) {

            if (student.studentId == studentId) {
                return student;
            }
        }

        return null;
    }

    void updateStudent(int studentId, String name, String email, String phone) {

        Student student = searchStudent(studentId);

        if (student != null) {

            student.name = name;
            student.email = email;
            student.phone = phone;

            System.out.println("Student updated successfully.");

        } else {

            System.out.println("Student not found.");
        }
    }

    void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            student.displayDetails();
            System.out.println("-----------------------------");
        }
    }
}