package SampleConcepts;
import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Roll Number: ");
        int roll = sc.nextInt();
        System.out.print("Age: ");
        int age = sc.nextInt();
        System.out.print("Gender: ");
        char gender = sc.next().charAt(0);
        System.out.print("Percentage: ");
        float percentage = sc.nextFloat();

        System.out.printf("Student: %s\nRoll: %d\nAge: %d\nGender: %c\nPercentage: %.2f%%\n",
                name, roll, age, gender, percentage);
        sc.close();
    }
}

