package SampleConcepts;
import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 2 integers: ");
        int a = sc.nextInt(), b = sc.nextInt();

        System.out.printf("a: %d (%s)\n", a, Integer.toBinaryString(a));
        System.out.printf("b: %d (%s)\n", b, Integer.toBinaryString(b));
        System.out.println("a & b: " + (a & b));
        System.out.println("a | b: " + (a | b));
        System.out.println("a ^ b: " + (a ^ b));
        System.out.println("a << 1: " + (a << 1));
        System.out.println("b >> 1: " + (b >> 1));
        sc.close();
    }
}
