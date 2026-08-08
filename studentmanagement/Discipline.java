package studentmanagement;

public class Discipline {

    int disciplineId;
    String name;
    String description;
    School school;

    Discipline(int disciplineId, String name, String description, School school) {
        this.disciplineId = disciplineId;
        this.name = name;
        this.description = description;
        this.school = school;
    }
}