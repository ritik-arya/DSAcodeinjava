public class findLarsestSecondEle {
    public static void secondLarge(int arr[]){
        int f_large=arr[0];
        int s_large=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>f_large){
                s_large=f_large;
                f_large=arr[i];
                
            }
            
        }
        System.out.println("Second large element is:  "+s_large);
    }
    public static void main(String[] args) {
      int[] arr ={25, 17, 9, 63, 41, 5, 78};
      secondLarge(arr);
    }
    
}
