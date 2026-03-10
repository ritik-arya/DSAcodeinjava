package stack;

public class basics {

    int top = -1;
    int size = 5;
    int arr[] = new int[size];

    // push operation
    void push(int data) {
        if (top == size - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        arr[++top] = data;
    }

    // pop operation
    int pop() {
        if (top == -1) {
            System.out.println("Stack is Underflow");
            return -1;

        }
        return arr[top--];

    }

    // peek element
    int peek() {
        return arr[top];
    }

    public static void main(String[] args) {
       basics s=new basics();
       s.push(1);
       s.push(2);
       s.push(3);
       s.pop();
       for (int i : s.arr) {
        System.out.print(i+" ");
        
       }
       System.out.println(s.peek());
    }

}
