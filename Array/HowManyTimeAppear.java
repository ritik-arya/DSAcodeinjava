
import java.util.ArrayList;
import java.util.Scanner;

public class HowManyTimeAppear {
    public static void howManyNoAppear(int arr[], int key) {
        ArrayList<Integer> indices = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                indices.add(i);
            }
        }
        if (indices.isEmpty()) {
            System.out.println("Not found");
        } else {
            System.out.print("Element " + key + " found at indices:");
            for (int idx : indices) {
                
                System.out.print(idx + " ");

            }
            System.out.println();
            System.out.println("Number Appere of is :  " +indices.size());
        }

    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] arr = { 5, 7, 5, 9, 11, 5, 7 };

        int key = input.nextInt();
        howManyNoAppear(arr, key);

    }

}
