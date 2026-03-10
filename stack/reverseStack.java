package stack;

import java.util.Stack;

public class reverseStack {

    // it responsible for push at bottom

    public static void pushAtBottom(Stack<Integer> bt, int value) {
        // base case hoga
        if (bt.isEmpty()) {
            bt.push(value);
            return;
        }

        // recursion hoga
        int peek = bt.pop();
        pushAtBottom(bt, value);
        bt.push(peek);

    }

    // i do ,reverse stack withaot using extra spece
    public static void reverse(Stack<Integer> st) {
        if (st.isEmpty()) {
            return;
        }

        // pop to top ele
        int data = st.pop();
        reverse(st);
        pushAtBottom(st, data);

    }

    public static void print(Stack<Integer> pt) {
        while (!pt.isEmpty()) {
            System.out.print(pt.pop() + " ");
        }

    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        reverse(s);
        print(s);

    }

}
