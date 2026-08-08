package studentmanagement;

public class Subject {

    int subjectId;
    String name;
    int credits;
    Faculty faculty;

    Subject(int subjectId, String name, int credits, Faculty faculty) {
        this.subjectId = subjectId;
        this.name = name;
        this.credits = credits;
        this.faculty = faculty;
    }
}