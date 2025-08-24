package lec6_exercise;
import java.util.Random;
import java.util.Scanner;
public class NumberGuessingGame {
    public static void main (String args[]) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        int randomNumber = random.nextInt(100)+1;
        
        System.out.println("I have thought of some numbers from 1 to 100. Guess what!");
        
        while (true) {
            System.out.print("Your guess: ");
            int guess = scanner.nextInt();
            
            if (guess>randomNumber) {
                System.out.println("Your number is higher than the secret number. ");
            } else if (guess<randomNumber) {
                System.out.println("Your number is lower than the secret number. ");
            } else {
                System.out.println("Congratulations! You guessed correctly!");
            }          
        }
    }
        
}

