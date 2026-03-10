import java.util.*;
public class sumOfNaturalNo {
    public static void natuaralNo(int n){
        int sum=n*(n+1)/2;
        System.out.println("Natural no Of "+n+"  :"+sum);
    }
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("Enter the no: ");
        int n=input.nextInt();
        natuaralNo(n);

    }
    
}
