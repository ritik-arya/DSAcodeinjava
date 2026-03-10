package stack;

import java.util.Stack;

public class stockSpamProblem {

    // solve to best approch

    public static void spanProblem(int stocks[], int span[]) {

        Stack<Integer> s = new Stack<>();
        s.push(0);
        span[0] = 1;
        for (int i = 1; i < span.length; i++) {
            int currPrice = stocks[i];
            while (!s.isEmpty() && currPrice > stocks[s.peek()]) {
                s.pop();
            }
            if (s.isEmpty()) {
                span[i] = i + 1;
            } else {
                int prevHigh = s.peek();
                span[i] = i - prevHigh;
            }
            s.push(i);

        }

    }

    public static void main(String[] args) {
        int stocks[] = { 100, 80, 60, 70, 60, 85, 100 };
        int span[] = new int[stocks.length];
        spanProblem(stocks, span);
         

    // print  
    for (int i : span) {
        System.out.print(i+" ");
    }
    }

}
