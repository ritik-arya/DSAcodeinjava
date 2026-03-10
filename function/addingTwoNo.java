
import java.util.Scanner;

public class addingTwoNo {
    public static int add(int a ,int b){
        int sum=a+b;
        return sum;
    }
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int a=input.nextInt();
        int b=input.nextInt();
      
        System.out.println(  add(a,b));
        
    }
    
}
