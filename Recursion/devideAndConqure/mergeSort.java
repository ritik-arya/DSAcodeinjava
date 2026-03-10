package devideAndConqure;

public class mergeSort {
       static int count=0;
    public static void mergeSort(int arr[], int si,int ei){
        // base case
        if(si>=ei) return;

        //kam
        int mid=si+(ei-si)/2;
        mergeSort(arr, si, mid);// solve left
        mergeSort(arr, mid+1, ei);// solve right
        merge(arr, si, mid, ei);
        
    }
    public static void merge(int arr[],int si, int mid, int ei){
        int temp[]= new int[ei-si+1];
        int n1=mid-si-1;
        int i=si;// its for 1 sorted part
        int j=mid+1;//its for 2 sorted part
        int k=0;// its for temp

        while(i<=mid && j<=ei){
            if(arr[i]<=arr[j]){
                temp[k++]=arr[i++];
                
            }else{
                count+=n1-i;
                temp[k++]=arr[j++];     
            } 
        }
        while(i<=mid){// jo array  bach jayenge us liya hai ki aa array of element aa jaye
            temp[k++]=arr[i++];
        }

        while(j<=ei){//similarlly
            temp[k++]=arr[j++];
        }
// copy temp to acctual array
        for (k=0,i = si; k<temp.length;k++, i++ ) {
            arr[i]=temp[k];
        }
    }
    public static void main(String[] args) {
        int arr[]={4,5,7,2,1,8,3,9};
        mergeSort(arr, 0, arr.length-1);
        for (int i : arr) {
            System.out.print(i+" ");
        }
        System.out.println(count);

        
    }
    
}
