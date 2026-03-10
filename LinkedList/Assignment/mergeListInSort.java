package LinkedList.Assignment;

public class mergeListInSort {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }

    }// tc O(1)

    static int size;
    public static Node head;// ye hamara data tracking pointer hai
    public static Node tail;

    public static void Addfirst(int data) {
        Node newNode = new Node(data);
        size++;
        // case lagega
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }// tc O(1)

    public static void print(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ->");
            temp = temp.next;
        }
        System.out.println("null");

    }// // tc O(n)

    public static Node merge(Node l1, Node l2) {
        // i sove this Q recursivelly
        // base case
        if (l1 == null)
            return l2;
        if (l2 == null)
            return l1;

        // recursive

        if (l1.data <= l2.data) {
            l1.next = merge(l1.next, l2);
            return l1;
        } else {
            l2.next = merge(l1, l2.next);
            return l2;
        }
    }

    public static void main(String[] args) {
        Node list1 = null;
        list1 = new Node(4);
        list1.next = new Node(6);
        list1.next.next = new Node(8);
        list1.next.next.next = new Node(10);
        Node list2 = null;
        list2 = new Node(1);
        list2.next = new Node(3);
        list2.next.next = new Node(5);
        list2.next.next.next =new  Node(7);
        Node list3=null;
        list3=new Node (12);
        list3.next=new Node (14);
        list3.next.next=new Node (18);
        list3.next.next.next=new Node (22);
        print(list1);
        print(list2);
        print(list3);
        Node sec=merge(list1, list2);
        print(sec);
        print(merge(sec, list3));

    }

}
