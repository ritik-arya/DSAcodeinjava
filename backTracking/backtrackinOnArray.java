public class backtrackinOnArray {

    public static void array(int arr[], int i, int val) {
        // base case
         if(i== arr.length){
            print(arr);
            return;
         }
        // recursive
        arr[i] = val;
        array(arr, i + 1, val + 1);
        arr[i]=arr[i]-2;// yaha per jab call stack back (return kar raha hai ) tab value me changes ho raha hai 
        // aur esi ko kahte hai backtracking (ki piche se bhi changes ho sake bbhai)

    }
    public static void print(int arr[]){
        for (int i : arr) {
             System.out.print(i+"  ");
        }
    }

    public static void main(String[] args) {
        int arr[] = new int[5];
        array(arr, 0, 1);
        System.out.println();
        print(arr);

    }

}
