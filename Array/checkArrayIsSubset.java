
import java.util.Arrays;

public class checkArrayIsSubset {

    public static boolean checkTheSubset(int arrA[], int arrB[]) {
        Arrays.sort(arrA);
        Arrays.sort(arrB);
        int i = 0;
        int j = 0;
        while (i < arrA.length && j < arrB.length) {
            if (arrA[i] == arrB[j]) {
                i++;
                j++;
            } else {
                i++;
            }
        }
        if (j == arrB.length) {
            return true;
        }
        return false;

    }

    public static void main(String[] args) {
        int arra[] = { 1, 2, 5, 4, 5 };
        int arrb[] = { 1, 2, 3 };
        System.out.println(checkTheSubset(arra, arrb));
    }
}
