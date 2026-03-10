import java.util.*;
import java.util.Scanner;

public class primeNomber {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        if(N==2){
            System.out.println(N+"Is prime number");

        }else{
           boolean isprime=true;
           for (int i = 2; i < Math.sqrt(N); i++){
               if(N%i==0){
                isprime=false;
               }
           }
           if(isprime){
            System.out.println(N+"   Is prime number");
           }else{
            System.out.println(N+"  Is Not prime number");
           }
        }
    }
    
}
