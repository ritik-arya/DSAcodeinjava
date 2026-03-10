import java.util.Scanner;

public class armstrongNo {
    public static boolean  Armstrong(int n){
        int artng=0;
        int num=n;
        String strNo= String.valueOf(n);
      int pow=strNo.length();
      while(n>0){
        int lastDi=n%10;
        artng=artng+(int)Math.pow(lastDi, pow);
        n=n/10;
      }
      if(num==artng){
        return true;
      }else{
        return false;
      }
      
    }
    public static void main(String[] args) {
          Scanner input=new Scanner(System.in);
          while(true){
        System.out.println("Enter your no:");
        int n=input.nextInt();
        if(Armstrong(n)){
            System.out.println("Armstrong Number");
        }else{
            System.out.println(" Not Armstrong Number");
        }
    }
       
    }
    
}
