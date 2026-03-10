package LinkedList;

public class meargeSort {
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

    public static void addFirst(int number) {
        // cerate a node
        Node newNode = new Node(number);

        if (head == null) {
            head = tail = newNode;
            return;
        }

        // link -> newnode=head;
        newNode.next = head;

        // now make head point
        head = newNode;

    }

    public static Node findMid(Node head) {
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static Node merge(Node head1, Node head2) {
        Node mergeLL = new Node(-1);
        Node temp = mergeLL;

        while (head1 != null && head2 != null) {
            if (head1.data <= head2.data) {
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }
        // remaining
        while (head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }
        while (head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }
        return mergeLL.next;
    }

    public static Node mergeSort(Node head) {
        // base case
        if (head == null || head.next == null) {
            return head;
        }

        // mid
        Node mid = findMid(head);

        // righthead
        Node rightHead = mid.next;
        mid.next = null;
        Node newLeft = mergeSort(head);
        Node newright = mergeSort(rightHead);
        // merge
        return merge(newLeft, newright);
    }

    public static void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static Node revers(Node headR) {
        // its prove just 3variable and 4 step
        Node curr = headR;
        Node prev = null;
        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public static void merging(Node LH, Node RH) {

        Node nextL;
        Node nextR;
        while (LH != null && RH != null) {
            nextL = LH.next;
            LH.next = RH;
            nextR = RH.next;
            RH.next = nextL;
            LH = nextL;
            RH = nextR;
        }
    }

    public static void zigZagList() {
        // mid
        Node leftH = head;
        Node mid = findMid(leftH);
        Node rightH = mid.next;
        mid.next = null;

        // reverse
        rightH = revers(rightH);
        // alternates Merge -Zig Zag
        merging(leftH, rightH);

    }

    public static void main(String[] args) {
        meargeSort ll = new meargeSort();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addFirst(4);
        ll.addFirst(5);
        ll.addFirst(8);

        print();

        zigZagList();
        print();
    }

}
