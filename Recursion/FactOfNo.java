public class FactOfNo {
    public static int factNo(int n) {
        if (n == 1) {
            return 1;
        }
        int fact = n * factNo(n - 1);
        return fact;

    }

    

    public static void main(String[] args) {
        // System.out.println( factNo(5));
       
       
        // int arr[]={1,2,6,4,5};
        // System.out.println( isSorted(arr, 0));
       
    }

}
