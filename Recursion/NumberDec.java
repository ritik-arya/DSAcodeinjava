public class NumberDec {
    public static void PrintDec(int n){
        // base case
        if (n==1){
            System.out.println("1");
            return;

        }
        System.out.println(n);
        PrintDec(n-1);
    }

    public static void PrintInc(int n){
        if (n==1){
            System.out.println("1");
            return;

        }
        PrintInc(n-1);
        System.out.println(n);
        
    }
    public static void main(String[] args) {
        // PrintDec(10);
        PrintInc(10);
    }
    
}
