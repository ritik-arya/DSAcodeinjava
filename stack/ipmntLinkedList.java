package stack;

public class ipmntLinkedList {

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    public static Node head;

    public static class Stack {

        // isEmpty
        public static boolean isEmpaty() {
            return head == null;

        }

        // push
        public static void push(int data) {
            Node newNode = new Node(data);
            if (isEmpaty()) {
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }

        // pop()
        public static int pop() {
            if (isEmpaty()) {
                return -1;
            }
            int top = head.data;
            head = head.next;
            return top;
        }

        // peek
        public static int peek() {
            if (isEmpaty()) {
                return -1;
            }
            return head.data;
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(5);
        s.push(6);
        s.push(8);
        s.push(2);
        s.push(10);
        s.pop();
        s.pop();
        s.pop();
        s.pop();
s.push(20);
        System.out.println(s.peek());
    }

}
