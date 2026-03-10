public class insertionSort {

    public static void print(int arr[]) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }

    public static void insertion(int arr[]) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1; 
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
            print(arr);
            System.out.println();

        }

    }

    public static void insertionRev(int arr[]) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] < key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
          

        }

    }

    public static void main(String[] args) {
        int arr[] = { 2, 4, 5, 1, 1 };
        insertionRev(arr);
        System.out.println("your actual arr:   ");
        print(arr);
    }

}
