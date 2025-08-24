package lec6_exercise;
import java.util.Scanner;
public class CalculateAverageUntil0isEntered {
    public static void main (String args[]) {
        Scanner scanner = new Scanner(System.in);
        int number;
        double sum = 0;
        int count = 0;
      
        System.out.print("Enter a number (enter 0 to stop): ");
        number = scanner.nextInt();
            
        while (number != 0) {
            sum += number;
            count++;

            System.out.print("Enter a number (enter 0 to stop): ");
            number = scanner.nextInt();
        }

        if (count > 0) {
            double average = sum / count;
            System.out.println("The average is: " + average);
        } else {
            System.out.println("No numbers entered to calculate average.");
        }
    }
}