package devideAndConqure;

public class RotatedAndsorted {
    public static int findIdx(int[] arr, int tar, int si, int ei) {
        // base
        if (si > ei) {
            return -1;
        }
        // kam
        int mid = (si + ei) / 2;

        // found
        if (arr[mid] == tar) {
            return mid;
        }

        // check line 1

        if (arr[si] <= arr[mid]) {
            // check left case a:
            if (arr[si] <= tar && tar <= arr[mid]) {
                return findIdx(arr, tar, si, mid - 1);
            } else {
                // right case b:
                return findIdx(arr, tar, mid + 1, ei);
            }

        } else {

            if (arr[mid] <= tar && tar <= arr[ei]) {
                return findIdx(arr, tar, mid + 1, ei);
            } else {
                return findIdx(arr, tar, si, mid - 1);
            }

        }

    }

    public static void main(String[] args) {
        // int arr[] = { 4, 5, 6, 7, 0, 1, 2 };
        // int tar = 0;
        // int find = findIdx(arr, tar, 0, arr.length - 1);
        // System.out.println(find);

        

    }

}
