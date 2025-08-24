package lec6_exercise;
import java.util.Scanner;
public class CalculateFactorial {
    public static void main (String args[]) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a non-negative int N: ");
        int n = scanner.nextInt();
        
        int factorial = 1;
        String explanation = "";
        for (int i=1;i<=n;i++) {
            factorial*=i;
        }
        System.out.println("The factorial of 5 is: " + factorial);
    }
}
