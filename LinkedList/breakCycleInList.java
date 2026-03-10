package LinkedList;

public class breakCycleInList {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    public static Node head;
    public static Node tail;

    // is cycle
    public static boolean detectCycle(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;// +1
            fast = fast.next.next; // +2
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    // breaking cycle in LinkedList

    public static void breakCycle() {
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                cycle = true;
                break;
            }
        }
        if (cycle == false) {
            return;
        }
        // breack
        slow = head;
        Node prev = null;
        while (slow != fast) {
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }
        prev.next = null;

    }

    public static void main(String[] args) {
        head = new Node(2);
        head.next = new Node(6);
        head.next.next = new Node(9);
        head.next.next.next = new Node(4);
        head.next.next.next.next = head.next;
         System.out.println(detectCycle(head));
         breakCycle();
         System.out.println(detectCycle(head));
    }

}
