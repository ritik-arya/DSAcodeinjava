class rotateArray {

    public static void rotatedArr(int arr[], int k) {
        int n = arr.length;
        for (int i = 0; i < k; i++) {

            int temp = arr[n - 1];
            for (int j = n - 1; j > 0; j--) {
                arr[j] = arr[j - 1];

            }
            arr[0] = temp;

        }
    } // time complexity is O(n^2)

    public static void printArr(int arr[]) {
        for (int i : arr) {
            System.out.print(i + "  ");
        }
    }

    // optimal solution
    public static void reverse(int arr[], int start, int end) {
        while (start < end) {
            int temp = arr[end];
            arr[end] = arr[start];
            arr[start] = temp;
            start++;
            end--;
        }
    }
    // time complexity is O(n) 
    // this is bestt approch

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8 };
        int k=3;
        System.out.println("Before rotated Array:   ");
        printArr(arr);
        reverse(arr, 0, arr.length-1);
        reverse(arr, 0, k-1);
        reverse(arr, k, arr.length-1);
        System.out.println("");
        System.out.println("After rotated Array:   ");
        // rotatedArr(arr, 3);
        printArr(arr);


    }
}