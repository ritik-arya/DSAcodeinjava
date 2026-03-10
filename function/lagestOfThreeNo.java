
import java.util.Scanner;

public class lagestOfThreeNo {
     public static void lagest(int a,int b ,int c){
            System.out.println("largest is: "+Math.max(Math.max(a, b),c));
     }
    public static void main(String[] args) {
        
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the thre no: ( with space ) ");
        int a=input.nextInt();
        int b=input.nextInt();
        int c=input.nextInt();
        lagest(a,b,c);
    }
    
}
