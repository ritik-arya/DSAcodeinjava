package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

// in Q give The ArrayList is sorted nad rotated
public class pairsort_Rotated {
    // static int left = 0;
    // static int right = 0;
    static ArrayList<Integer> idx = new ArrayList<>();

    // public static void splitLR(ArrayList<Integer> list) {
    // for (int i = 0; i < list.size(); i++) {
    // if (list.get(i) > list.get(i + 1)) {
    // right = i;
    // left = i + 1;
    // return;
    // }

    // }
    // }// Time Complexty O(n)

    public static boolean pairSum(ArrayList<Integer> list, int target) {
        int n = list.size();
        int br = -1;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) > list.get(i + 1)) {
                br = i;
                break;
            }

        }
        int left=br+1;
        int right=br;
        while (left != right) {
            if (list.get(left) + list.get(right) == target) {
                idx.add(left);
                idx.add(right);
                return true;
            }
            if (list.get(left) + list.get(right) < target) {
                left = (left + 1) % n; // yaha per modular operater hai ye sidhe modulus value dega
            } else {
                right = (n + right - 1) % n;// ye end(index) execute hone ke bad hone ke baad index ko rated karne me
                                            // sahayata karta hai
            }
        }
        return false;
    } // Time Complexity :-O(n)

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(12);
        list.add(15);
        list.add(3);
        list.add(7);
        list.add(9);
        list.add(10);
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your target no:  ");
        int target = sc.nextInt();
        // splitLR(list);
       
        if (pairSum(list, target)) {
            System.out.println("Yes ,target is Exist In array");
        } else {
            System.out.println("No,Any Sum value are Exist");
        }
        System.out.println(idx);
    }

}
