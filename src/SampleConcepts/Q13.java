package SampleConcepts;
class Student {
    int id;
    String name;
    static String college;

    static {
        college = "ABC College";
    }

    static void changeCollege(String newName) {
        college = newName;
    }

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println(id + " " + name + " " + college);
    }
}
public class Q13
{
    public static void main(String[] args) {
        Student s1 = new Student(1, "John");
        Student s2 = new Student(2, "Jane");
        s1.display();
        s2.display();
        Student.changeCollege("XYZ University");
        s1.display();
        s2.display();
    }
}
