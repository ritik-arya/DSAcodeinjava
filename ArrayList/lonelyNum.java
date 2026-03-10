package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class lonelyNum {

       public static  List<Integer> findLonely(int[] nums) {
        int n=nums.length;
        ArrayList<Integer> ans = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < n ; i++) {
            if (((i == 0) || (nums[i] - nums[i - 1] > 1)) && ((i ==n-1) || (nums[i + 1] - nums[i] > 1))) {
                ans.add(nums[i]);
            }
        }
        return ans;
        // TC =O(n)

    }
    public static void main(String[] args) {
        int arr[]={10,5,6,8};
        
        System.out.println(findLonely(arr));
    }
    
}
