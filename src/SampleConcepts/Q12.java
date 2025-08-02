package SampleConcepts;


public class Q12 {
    public static void main(String[] args) {
        final int x = 100;
        // x = 200; // ❌ Compile-time error: cannot assign a value to final variable
        System.out.println("x = " + x);
    }
}
