package SampleConcepts;


class studentt {
    int id;
    String name;
    String course;

    studentt() {
        this(0, "Default", "N/A"); // Constructor chaining
    }

    studentt(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    void display() {
        System.out.println(id + " " + name + " " + course);
    }
}
public class Q15
{
    public static void main(String[] args) {
        studentt s1 = new studentt();
        studentt s2 = new studentt(101, "Ram", "Java");
        s1.display();
        s2.display();
    }
}
