public class thirdLast {
     public static void thirdLarge(int arr[]){
        int f_large=arr[0];
        int s_large=arr[0];
        int t_large=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>f_large){
                t_large=s_large;
                s_large=f_large;
                f_large=arr[i];  
            }
            else if(arr[i]>s_large && arr[i]!=f_large){
                t_large=s_large;
                s_large=arr[i];
            }else if (arr[i]>t_large && arr[i]!=s_large && arr[i]!=f_large) {
                t_large=s_large;
                
            }
            
        }
        System.out.println("third large element is:  "+t_large);
    }
    public static void main(String[] args) {
         int[] arr ={25, 17, 9, 63, 41, 5, 78};
      thirdLarge(arr);
    }
    
}
