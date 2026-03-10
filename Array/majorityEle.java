public class majorityEle {
    public static void majority(int arr[]) {
        int count = 1;
        int candidate = 0;
       
         for (int num : arr) {
            if (count == 0) {
                candidate = num; 
            }
            if (num == candidate) {
                count++;  
            } else {
              count--; 
            }
        }
        System.out.println(candidate);
    }

    public static void main(String[] args) {
        int arr[] = { 1,2,3,1,2,3,1,2,2,3,3,4};
        majority(arr);
    }

}
