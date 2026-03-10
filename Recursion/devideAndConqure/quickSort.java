package devideAndConqure;

public class quickSort {

    public static void quicksort(int arr[], int si, int ei) {

        if (si >= ei) {
            return;
        }
        int idxp = partition(arr, si, ei);
        quicksort(arr, si, idxp - 1);// for left sort
        quicksort(arr, idxp + 1, ei);// for the right
    }

    public static int partition(int arr[], int si, int ei) {

        int pivot = arr[ei];
        int i = si - 1;
        for (int j = si; j < ei; j++) {

            if (arr[j] <= pivot) {
                i++;
                // swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
        // swap
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;

        return i;
    }

    public static void main(String[] args) {
        int arr[] = { 6, 3, 9, 8, 2, 5 };
        quicksort(arr, 0, arr.length-1);
        for (int i : arr) {
            System.out.print(i+" ");
        }

    }

}
