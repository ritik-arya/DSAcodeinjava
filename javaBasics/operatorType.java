import java.util.Scanner;

public class operatorType {
    public static void main(String[] args) {
        // int a=2;
        // int b=5;
        // int exp1=(a*b/a);
        // int exp2=(a*(b/a));
        // System.out.println(exp1+",");
        // System.out.println(exp2);
        // int x = 9, y = 12;
        // int a = 2, b = 4, c = 6;
        // int exp = 4/3 * (x + 34) + 9 * (a + b * c) + (3 + y * (2 + a)) / (a + b*y);
        // System.out.println(exp);
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the First num:");
        int a= sc.nextInt();
        System.out.println("Enter the Second num:");
        int b= sc.nextInt();
        int sum= a-b;
        System.out.println("Sum is: "+sum);
    }
}
