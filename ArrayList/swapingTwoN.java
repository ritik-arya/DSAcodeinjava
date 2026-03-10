package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class swapingTwoN {

    public static void swap(ArrayList<Integer>list,int idx1,int idx2){
        int temp=list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);

    }
    public static void main(String[] args) {
        ArrayList<Integer>list= new ArrayList<>();
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(8);
        int arr[]={3,5,7,2,6,4,8,3,9,7,5};
        swap(list, 0, 3);
        System.out.println(list);
        // Collections.sort(list);
        Arrays.sort();
        System.out.println(list);

        // in dessending Order

        // Collections.sort(list,Collections.reverseOrder());
        // System.out.println(list);


    }
    
}
