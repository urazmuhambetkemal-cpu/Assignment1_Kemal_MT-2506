package entities;

import interfaces.IStudy;

public final class Student extends Human implements IStudy {

    private final String university;

    public Student(String name, String university) {
        super(name);
        this.university = university;
    }

    public void study() {
        System.out.println(name + " studies");
    }

    public void takeExam() {
        System.out.println(name + " takes exam");
    }

    public void info() {
        System.out.println("Student: " + name);
    }

    public final void showUniversity() {
        System.out.println(university);
    }
}