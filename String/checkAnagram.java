
import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Stream;

public class checkAnagram {
    public static boolean anagrams(String s1, String s2){
        if(s1.length()!=s2.length()){
            return false;
        }
        // to  convert in the char Array 
        char str1[]=s1.toCharArray();
        char str2[]=s2.toCharArray();
        // to sort the char Array
        Arrays.sort(str1);
        Arrays.sort(str2);
        System.out.println();
        // comparing both sorted Array
        if (Arrays.equals(str1, str2)){
            return  true;
        }
        return false;

    }
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         String s1= sc.nextLine();
         String s2= sc.nextLine();
         if (anagrams(s1, s2)){
            System.out.println(" the both string is Anagram");
         }else {
              System.out.println(" the both string not Anagram");
         }

    }
    
}
