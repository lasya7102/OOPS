package SampleConcepts;


import java.util.Scanner;

public class Q11{
    final static double PI = 3.14159;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        double area = PI * r * r;
        double circumference = 2 * PI * r;

        System.out.println("Area: " + area);
        System.out.println("Circumference: " + circumference);
        sc.close();
    }
}

