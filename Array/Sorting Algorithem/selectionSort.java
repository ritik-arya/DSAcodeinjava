public class selectionSort {

    public static void print(int arr[]) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }

    public static void SelectionSort(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) { // if idx value greater than arr of j then execute
                    minIdx = j;
                }
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;

            print(arr);
            System.out.println();

        }
    }

    public static void SelectionSortRev(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;

            print(arr);
            System.out.println();

        }
    }

    public static void main(String[] args) {
        int arr[] = { 3, 5, 1, 1, 4 };
        SelectionSortRev(arr);
        System.out.println("your acctual sorting number:  ");
        print(arr);
    }

}
