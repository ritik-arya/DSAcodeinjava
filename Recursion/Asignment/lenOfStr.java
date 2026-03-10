package Asignment;

public class lenOfStr {
    public static int lenghtStr(String str){
        // base case 
        if(str.equals(""))return 0;

        return 1+lenghtStr(str.substring(1));
    }
      public static int findLength(String s, int index) {
        try {
            s.charAt(index);   // agar index valid hai, ye chalega
        } catch (Exception e) {
            return 0;          // invalid index = end of string
        }

        return 1 + findLength(s, index + 1);
    }
    public static void main(String[] args) {
        String str="ritik";
        System.out.println(findLength(str, 0));

        
    }
    
}
