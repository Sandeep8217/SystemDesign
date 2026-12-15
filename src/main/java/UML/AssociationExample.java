package UML;

public class AssociationExample {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("Sandeep");
        Student student = new Student("shreya");

        teacher.teach(student);
    }
}
//class Student{
//    private final String name;
//
//    Student(String name){
//        this.name = name;
//    }
//
//    public String getName(){
//        return name;
//    }
//}
class Teacher{
    private final String name;

    Teacher(String name){
        this.name = name;
    }

    public void teach(Student student){
        System.out.println(name + " teaches" + " Mr : " + student.getName());
    }
}
