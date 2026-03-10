import java.util.Scanner;

public class fabunaciiSeriese {
    public static void fabunaciiSeriese(int n) {
        int n1 = 0;
        int n2 = 1;
        System.out.print(n1 + " " + n2);
        while (n > 0) {
            int n3 = n1 + n2;
            System.out.print(" " + n3 + " ");
            n1 = n2;
            n2 = n3;
            n--;
        }
    }

    public static int power(int base, int Exp) {
        int mul = 1;
        while (Exp > 0) {
            mul = mul * base;
            Exp--;
        }
        
        return mul;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the no: ");
        int n = input.nextInt();
        int e = input.nextInt();
        
        System.out.println(power(n, e));

    }

}
