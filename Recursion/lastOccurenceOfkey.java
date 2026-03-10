public class lastOccurenceOfkey {
    public static int last_Occurence(int arr[], int key, int i) {
        if (i == 0) {
            return -1;
        }
        if (arr[i] == key) {
            return i;
        }
        return last_Occurence(arr, key, i - 1);
    }//best approch is
     
      public static int lst_Occu(int arr[], int key, int i) {
        if (i == arr.length) {
            return -1;
        }
        int isfound=lst_Occu(arr, key, i+1);
        if (isfound==-1&& arr[i] == key) {
            return i;
        }
       return isfound;
    }
    public static void main(String[] args) {
        int arr[] = { 4, 6, 7, 8, 9, 10, 7 };
        System.out.println(lst_Occu(arr, 10, 0));
    }

}
