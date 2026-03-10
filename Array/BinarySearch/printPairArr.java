package BinarySearch;

public class printPairArr {
    public static void PairArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                System.out.print("(" + arr[i] + "," + arr[j] + ") ");
            }
            System.out.println();
        }
    }
// optinal
    public static void revPairArr(int arr[]) {
        for (int i =arr.length-1; i >=1; i--) {
            for (int j = 0; j <i; j++) {
                System.out.print("(" + arr[i] + "," + arr[j] + ") ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int arr[] = { 4, 6, 8, 10, 12 };
        // SubArray(arr);
        revPairArr(arr);
    }

}
