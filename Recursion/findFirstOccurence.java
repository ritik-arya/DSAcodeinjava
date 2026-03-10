public class findFirstOccurence {
     public static int F_occurence(int arr[], int key, int i) {
        if (i == arr.length) {
            return -1;
        }
        if (arr[i] == key) {
            return i;
        }
        return F_occurence(arr, key, i + 1);
    }
    public static void main(String[] args) {
         int arr[] = { 4, 6, 7, 8, 9, 10, 7 };
        System.out.println(F_occurence(arr, 71, 0));
    }
}
