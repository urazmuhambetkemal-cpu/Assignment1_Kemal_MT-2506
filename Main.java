import entities.*;
import interfaces.*;

public class Main {
    public static void main(String[] args) {

        Human h1 = new Student("Alex", "AITU");
        Human h2 = new Employee("Bob", 2000);

        Student s = new Student("Tom", "KBTU");
        Employee e = new Employee("John", 3000);

        IStudy st = new Student("Anna", "SDU");
        IWork wk = new Employee("Mike", 4000);

        h1.info();
        h2.info();

        s.study();
        s.takeExam();
        s.showUniversity();

        e.work();
        System.out.println(e.getSalary());

        st.study();
        wk.work();
    }
}
