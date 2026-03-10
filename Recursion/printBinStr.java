public class printBinStr {
    public static void printBinString(int n, int Lplace, String str ){
        if(n==0){
            System.out.println(str);
            return;
        }
         printBinString(n-1, 0, str+"0");
         if(Lplace==0){
            printBinString(n-1, 1, str+"1");
         }
    }
    public static void main(String[] args) {
         printBinString(3, 0, "");
    }
    
}
