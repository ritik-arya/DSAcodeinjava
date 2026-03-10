import java.util.Scanner;

public class butterfly {
    public static void main(String[] args) {
        
        Scanner inp=new Scanner(System.in);
        int n=inp.nextInt();
         for (int i = 0; i <n; i++) {
           for (int j = 0; j <=i; j++) {
           System.out.print( "*");
           } 
           for (int j = 0; j < n+1; j++) {
             if(i==0 || i==n-1 || j==0|| j==n){
                System.out.print("*");
             }
             else{
                System.out.print(" ");
             }
           } 
           System.out.println();
        }  
    }
}
