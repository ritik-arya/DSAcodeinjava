import java.util.Scanner;

public class mathmaticaOperation {

         public static void math(int a, int b){
            System.out.println(Math.max(a, b));
            System.out.println(Math.min(a, b));
            System.out.println(Math.pow(a, b));
            System.out.println(Math.sqrt(a));
        System.out.println(Math.abs(a));
        
         }

    public static void main(String[] args) {
          Scanner input=new Scanner(System.in);
        System.out.println("Enter your first no:");
        int a=input.nextInt();
        System.out.println("Enter your second  no:");
        int b=input.nextInt();
        math(a, b);
    }
    
}
