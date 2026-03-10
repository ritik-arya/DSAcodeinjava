import  java.util.*;
public class IsPalindrom {
    public static boolean isPLN(String str){
        
        for (int i = 0; i < str.length()/2; i++) {
            if(str.charAt(i)!= str.charAt(str.length()-i-1)){
                return false;
            }
            
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String str=sc.nextLine();
        if(isPLN(str)){
            System.out.println("Is palindrome");
        }else{
            System.out.println("Not palindrome");
        }
    }
    
}
