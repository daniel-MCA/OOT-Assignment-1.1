package studentmanagement;

public class Faculty {

    int facultyId;
    String name;
    String email;
    String phone;
    Discipline discipline;

    Faculty(int facultyId, String name, String email, String phone, Discipline discipline) {
        this.facultyId = facultyId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.discipline = discipline;
    }
}