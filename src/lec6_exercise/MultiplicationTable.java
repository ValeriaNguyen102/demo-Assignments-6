package lec6_exercise;
import java.util.Scanner;
public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an int from 2 to 9: ");
        int n = scanner.nextInt();
        
        for (int i=1;i<=10;i++) {
            int result=n*i;
            System.out.println(n + " * " + i + " = " + result);
        }
    }
}