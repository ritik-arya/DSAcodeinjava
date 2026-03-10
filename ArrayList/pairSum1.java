package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

// brote Force Approch 
public class pairSum1 {
    static ArrayList<Integer> idx = new ArrayList<>();

    public static void pairSum(ArrayList<Integer> list, int target) {

        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(i) + list.get(j) == target) {
                    idx.add(i);
                    idx.add(j);
                    return;
                }
            }
        }

    }

    // the Time complexity is O(n^2);

    // Now optimal approches
    // 2 pointer Aproch
    public static boolean pairSum2ptr(ArrayList<Integer> list, int target) {

        int left = 0;
        int right = list.size() - 1;

        while (left != right) {
            if (list.get(left) + list.get(right) == target) {
                return true;
            }
            if (list.get(left) + list.get(right) < target) {
                left++;
            } else {
                right--;
            }
        }
        return false;

    }// time Comlexity is O(n);  and this is ways of optimal case;

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your target no:  ");
        int target = sc.nextInt();
        // pairSum(list, target);
        // System.out.println(idx);
        if(pairSum2ptr(list, target)){
        System.out.println( "Yes ,target is Exist In array");
        }else{
        System.out.println("No,Any Sum value are Exist");
        }

    }

}
