package BinarySearch;

public class arrayTwice {
    public static boolean NumTwice(int arr[]) {

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    return false;
                }

            }

        }
        return true;

    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4 };

        if (NumTwice(arr)) {
            System.out.println("The array is destict");
        } else {
            System.out.println("Yes oresent Towis No ");
        }
    }

}
