package SampleConcepts;




class Person {
    String name;

    Person(String name) {
        this.name = name;
    }

    void show() {
        System.out.println("Name: " + name);
    }
}

class s extends Person {
    int roll;

    s(String name, int roll) {
        super(name); // Call parent constructor
        this.roll = roll;
    }

    void display() {
        super.show(); // Call parent method
        System.out.println("Roll: " + roll);
    }
}
    public class Q16 {

    public static void main(String[] args) {
        s s1 = new s("Ravi", 101);
        s1.display();
    }
}
