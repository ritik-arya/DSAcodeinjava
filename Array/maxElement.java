public class maxElement { 
    public static void MaxEle(int arr[]){
        int max=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max){
                max=arr[i];
            }
            
        }
        System.out.println("max is: "+max);
    }
    public static void MinEle(int arr[]){
        int min=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]<min){
                min=arr[i];
            }   
        }
        System.out.println("min is: "+min);
    }
    public static void main(String[] args) {
         int[] arr ={25, 17, 9, 63, 41, 5, 78};
        //  MaxEle(arr);
        MinEle(arr);
    }
    
}
