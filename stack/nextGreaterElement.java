package stack;

import java.util.Stack;

public class nextGreaterElement {
    // solve by brute force
    public static void nextGreater(int[] arr, int[] nextG) {
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                nextG[i] = -1;
                break;
            }
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    nextG[i] = arr[j];
                    break;
                } else {
                    nextG[i] = -1;
                }

            }

        }
    }

    // now solve to optimal approch

    public static void nextGelement(int[] arr, int[] nextG) {
        Stack<Integer> s = new Stack<>();
        for (int i = arr.length - 1; i >= 0; i--) {

            while (!s.isEmpty() && s.peek() <= arr[i]) {
                s.pop();

            }
            if (s.isEmpty()) {
                nextG[i] = -1;
            } else {  
                nextG[i] = s.peek();
            }

            s.push(arr[i]);

        }
    }

    public static void main(String[] args) {
        int arr[] = { 6, 8, 0, 1, 3 };
        int NextG[] = new int[arr.length];
        // nextGreater(arr, NextG);
        nextGelement(arr, NextG);
        for (int i : NextG) {
            System.out.print(i + " ");
        }
    }

}
