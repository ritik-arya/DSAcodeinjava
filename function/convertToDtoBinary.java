
import java.util.Scanner;

public class convertToDtoBinary {

    public static void DtoB(int n) {
        int binary = 0;
        int base = 1;
        int mynum = n;
        while (n > 0) {
            int disit = n % 2;
            binary = binary + disit * base;
            n = n / 2;
            base = base * 10;
        }
        System.out.println("Your binary number of" + mynum + "is:  " + binary);
    }

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your decimal no:");
        int n=input.nextInt();
        
    }
}
