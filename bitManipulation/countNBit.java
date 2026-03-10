public class countNBit {
     public int[] countBits(int n) {
        int bits[]=new int[n+1];
        bits[0]=0;
        for(int i=1; i<bits.length; i++){
            int count=0;
             int x = i;
            while(x>0){
                if((x&1)!=0){
                    count++;
                }
                x=x>>1;
            }
            bits[i]=count;
        }
      return bits;  
    }
    public static void main(String[] args) {
       countNBit s = new countNBit();   // object banaya
        int ans[] = s.countBits(5);    // function call

        // print array
        for (int x : ans) {
            System.out.print(x + " ");
        }
    }
    
}
//    int[] ans = new int[n + 1];

//         for (int i = 1; i <= n; i++) {
//             ans[i] = ans[i >> 1] + (i & 1);
//         }

//         return ans;
//     }
