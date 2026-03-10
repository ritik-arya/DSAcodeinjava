import java.util.Scanner;
public class checkYourbill {
    public static void main(String[] args) {
          Scanner sc= new Scanner(System.in);
        System.out.println("Hey,");
        System.out.print("Enter your used Unit:  ");
        int Unit=sc.nextInt();
        int bill;
        if(Unit>=0 && Unit<=100){
           bill=Unit*5;
        }else if(Unit>100 && Unit<=200){
           bill=Unit*7;
        }else{
            bill=Unit*12;
        }
        System.out.println("Your bill is: "+bill+"  ->"+((bill>1500)?"High Usages":"Noramal Usages"));
    }
    
}
