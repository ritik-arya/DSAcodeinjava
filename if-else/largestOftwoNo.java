
import java.util.Scanner;

class largestOftwoNo{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the first No:"+"  ");
        int a=sc.nextInt(); 
        System.out.println();
        System.out.print("Enter the second No:"+"  ");
        int b=sc.nextInt();
        if(a>b){
            System.out.println("a is greter");
        }else{
            System.out.println("b is greter");
        }
    }
}