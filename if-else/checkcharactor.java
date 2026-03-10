
import java.util.Scanner;

public class checkcharactor {
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.println("Press Any Key:  ");
        char ch=sc.next().charAt(0);
        String result=(ch>='A' && ch<='Z')?"UPPERCASECHARACTAR":(ch>='a' && ch<='z')?"LOWERCASECHARACTAR":(ch>='0' && ch<='9')?"NUMBER":"spacial charactar";
        System.out.println("key is:   "+result);
    }
    
}
