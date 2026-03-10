package Asignment;

public class printIdxInArr {
    public static void printAllidx(int arr[], int idx, int key) {
        if (idx == arr.length)
            return;
        if (arr[idx] == key) {// its check for the array [i]== key or not 
            System.out.print(idx + "  ");
        }
        printAllidx(arr, idx + 1, key); // its fun are call to itself

    }

    public static void main(String[] args) {
        int arr[] = { 3,2, 4, 5, 6, 2, 7, 2, 2 };
        int key = 2;
        printAllidx(arr, 0, key);
    }

}
