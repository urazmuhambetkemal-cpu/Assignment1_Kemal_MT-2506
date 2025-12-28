package entities;

import interfaces.IStudy;
import interfaces.IWork;

public class Employee extends Human implements IStudy, IWork {

    private int salary;

    public Employee(String name, int salary) {
        super(name);
        this.salary = salary;
    }

    public void work() {
        System.out.println(name + " works");
    }

    public int getSalary() {
        return salary;
    }

    public void study() {
        System.out.println(name + " studies");
    }

    public void takeExam() {
        System.out.println(name + " passed exam");
    }

    public void info() {
        System.out.println("Employee: " + name);
    }
}