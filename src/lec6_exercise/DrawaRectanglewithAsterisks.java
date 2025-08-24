package lec6_exercise;
import java.util.Scanner;
public class DrawaRectanglewithAsterisks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter height: ");
        int h = scanner.nextInt();
        
        System.out.print("Enter width : ");
        int w = scanner.nextInt(); 
        
        for (int i=1;i<=h;i++) {
            for (int j=1;j<=w;j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
