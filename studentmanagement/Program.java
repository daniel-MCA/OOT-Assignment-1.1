package studentmanagement;

import java.util.ArrayList;

public class Program {

    int programId;
    String name;
    String level;
    String duration;
    Discipline discipline;

    ArrayList<Subject> subjects = new ArrayList<>();

    Program(int programId, String name, String level, String duration, Discipline discipline) {
        this.programId = programId;
        this.name = name;
        this.level = level;
        this.duration = duration;
        this.discipline = discipline;
    }

    void addSubject(Subject subject) {
        subjects.add(subject);
    }
}