import java.util.Scanner;

public class binaryTodesimal {
    public static void binNom(int n){
        int pow=0;
        int mynum=n;
        int decimal=0;
        while(n>0){
            int lastDisit=n%10;
            decimal=decimal+(lastDisit*(int)Math.pow(2, pow));
            pow++;
            n=n/10;
        }
        System.out.println("Desimal of "+mynum+":  "+decimal);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (true) { 
             System.out.print("Enter the binary no (must be 0 OR 1 form):   ");
        int n = input.nextInt();
         binNom(n);
        }
       
    }
    
}
