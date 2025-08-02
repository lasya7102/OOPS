package SampleConcepts;
import java.util.Scanner;
public class Q7 {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter 3 numbers: ");
	        double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();

	        double avg = (a + b + c) / 3.0;
	        System.out.println("Average: " + avg);
	        sc.close();
	    }
	

}
