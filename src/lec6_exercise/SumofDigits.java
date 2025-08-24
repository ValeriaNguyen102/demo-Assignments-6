package lec6_exercise;
import java.util.Scanner;
public class SumofDigits {
    public static void main (String args[]) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a positive interger: ");
        int a = scanner.nextInt();
        int sum = 0; 
  
        while (a>0) {
             int digits = a % 10;
             sum = sum + digits;
             a = a / 10;
        }
        System.out.println(" The sum of the digits is: " + sum ); 
    }
}
