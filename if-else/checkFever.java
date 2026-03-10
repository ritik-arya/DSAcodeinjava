
import java.util.Scanner;

public class checkFever {
    public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
         System.out.print("Enter yuor tempreture:  ");
        double temp=sc.nextDouble();
          if(temp>100){
            System.out.println("have fever");
        }else if (temp==100) {
           System.out.println("have normal");
            
        }
         else{
            System.out.println("not fever");
        }
    }
    
}
