import java.util.Scanner;

public class Floyidstringle {
     public static void main(String[] args) {
        
        Scanner inp=new Scanner(System.in);
        int n=inp.nextInt();
        int count=1;
        for (int i =0; i <=n; i++) {
           for (int j = 0; j <i; j++) {
           System.out.print(count +"  ");
           count++;
           } 
           System.out.println();
        }
    }
    
}
