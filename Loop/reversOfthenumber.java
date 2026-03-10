 import  java.util.*;
 public class reversOfthenumber {
    public static void main(String[] args) {
        

        Scanner sc =new Scanner(System.in);
        System.out.println("Enter your Number:  ");
       int N=sc.nextInt();
       int reverse=0;
       while(0<N){
                  
        int lastDigit=N%10;
        reverse=(reverse*10)+lastDigit;
        N=N/10;
       }
       System.out.println("your Reverse Nomber Is :   "+reverse);
    }
    
}
