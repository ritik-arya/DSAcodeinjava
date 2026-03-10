public class countSort {
    public static void print(int arr[]) {
        for (int i : arr) {
            System.out.print(i + " ");

        }
    }

    public static void Countsort(int arr[]) {
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            largest = Math.max(largest, arr[i]); // these finnd the max of element
        }
        int count[] = new int[largest + 1];// creating the space
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++; // store the fraquency of element

        }
        int j = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) { // print the frequency of the element
                arr[j] = i;
                j++;
                count[i]--;
            }

        }

    }

    public static void CountsortRev(int arr[]) {
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            largest = Math.max(largest, arr[i]);
        }
        int count[] = new int[largest + 1];
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;

        }
        int j = 0;
        for (int i = count.length-1; i >=0; i--) {
            while (count[i] >0) {
                arr[j] = i;
                j++;
                count[i]--;
            }

        }

    }

    public static void main(String[] args) {
        int arr[] = { 3, 5, 1, 1, 4 };
        CountsortRev(arr);
        System.out.println("your acctual sorting number:  ");
        print(arr);
    }

}
