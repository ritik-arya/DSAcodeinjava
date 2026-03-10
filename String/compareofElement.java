public class compareofElement {
    public static void main(String[] args) {
        String str1="ritik";
        String str2="ritik";
        String str3=new String("ritik");
        if (str1==str2){
            System.out.println("equal to");
        }else{
            System.out.println("not equal to");
        }
        if (str1.equals(str3)){
            System.out.println("equal to");
        }else{
            System.out.println("not equal to");
        }
    }
    
}
