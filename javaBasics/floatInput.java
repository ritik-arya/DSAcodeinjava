
import java.util.Scanner;

public class floatInput {
    public static void main(String[] args) {
    //    Scanner scanner = new Scanner(System.in);
    //   String str=sc.nextLine();
    // int myInt = scanner.nextInt();
    // scanner.close();

    // System.out.println("myString is: " + myString);
    // System.out.println("myInt is: " + myInt);
         
    // }
Scanner scan = new Scanner(System.in);
        int i = scan.nextInt();
       
        double d = scan.nextDouble();
        String s = scan.nextLine();

        scan.close();

        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);
    }
}
