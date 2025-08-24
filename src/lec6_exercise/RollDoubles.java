package lec6_exercise;
import java.util.Random;
public class RollDoubles {
    public static void main(String[] args) {
        Random random = new Random();
        
        int die1, die2;
        int count = 0;
        
        do {
            die1 = random.nextInt(6) + 1;
            die2 = random.nextInt(6) + 1;
            count++;
            
            System.out.println("Roll " + count + ": " + die1 + " and " + die2);
        } while (die1 != die2);
        
         System.out.println("You rolled doubles after " + count + " tries!");
    }
}
