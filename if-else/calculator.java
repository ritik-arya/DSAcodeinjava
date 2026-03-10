
import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter  first no: ");
        int num1 =sc.nextInt();
         System.out.println("Enter  second no: ");
        int num2=sc.nextInt();
         System.out.println("Enter operator: ");
        char ch=sc.next().charAt(0);
        switch (ch) {
            case '+':System.out.println("sum :"+(num1+num2));
                break;
            case '-':System.out.println("sub :"+(num1-num2));
                break;
            case '*':System.out.println("mul :"+(num1*num2));
                break;
            case '/':System.out.println("div :"+(num1/num2));
                break;
            case '%':System.out.println("mod :"+(num1%num2));
                break;
            default:
               System.out.println("Wrong operator");
        }
    }
    
}
