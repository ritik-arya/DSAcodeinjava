package stack;

import java.util.Stack;

public class pushInBottom {
    public static void pushInBotm(Stack<Integer> item, int data) {
        // base case
        if (item.isEmpty()) {
            item.push(data);
            return;
        }
        // kam
        int peek = item.pop();

        // recursion
        pushInBotm(item, data);

        // bactracking hogi
        item.push(peek);
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
       pushInBotm(s, 5);
       System.out.println(s);

    }

}
