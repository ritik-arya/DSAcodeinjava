
import java.util.Scanner;

public class binomialCoficient {
    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        
        return fact;
    }

    public static int binCoff(int n, int r) {
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int fact_nmr = factorial(n - r);
        int cofficiant =fact_n/(fact_r*fact_nmr);
        
        return cofficiant;

    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the n (must be big number):   ");
        int n = input.nextInt();
        System.out.println("Entr the r (must be Small number):   ");
        int r = input.nextInt();
         System.out.println("Your Cofficient is :  "+ binCoff(n, r));
    }

}
