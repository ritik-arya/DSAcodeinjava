
import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:  ");
        int N = sc.nextInt();

        double fact = 1;
        for (int i = N; i >= 1; i--) {
            fact = fact * i;
        }
        System.out.println("Factorial No is:   " + fact);
    }
}
