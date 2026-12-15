package UML;

import java.util.ArrayList;
import java.util.List;

class ClassRoom {
    private String name;
    private List<Student> students;

    ClassRoom(String name, List<Student> students) {
        this.name = name;
        this.students = students;
    }

    public void ShowStudents() {
        System.out.println(name);
        for (Student stud : students) {
            System.out.println(stud.getName());
        }
    }
}

class Student {
    private String name;

    Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

public class AggregationExample {
    public static void main(String[] args) {
        Student s = new Student("Sandeep");
        Student s1 = new Student("Shreya");

        List<Student> students = new ArrayList<>();
        students.add(s);
        students.add(s1);

        ClassRoom cr = new ClassRoom("SandeepClass", students);

        cr.ShowStudents();

    }
}
