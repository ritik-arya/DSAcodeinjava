
import java.util.ArrayList;

public class LastAndFirstIdx {
    public static void FAndLIndices(int[] arr, int key) {
        ArrayList<Integer> indices = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                indices.add(i);
            }
        }
        System.out.println("First occurrence at index:  " +indices.get(0));
        System.out.println("First occurrence at index:  "+indices.get(indices.size()-1));
    }

    public static void main(String[] args) {

        int[] arr = { 5, 7, 5, 9, 11, 5, 7 };
        int key=5;
        FAndLIndices(arr, key);
    }

}
