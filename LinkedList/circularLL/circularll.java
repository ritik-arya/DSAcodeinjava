package LinkedList.circularLL;

public class circularll {

    public static class Node {
        int data;
        Node next;
        // Node prev;

        // cunstructor
        // public Node(int data) {
        // this.data = data;
        // }
    }

    public static Node head;// this is responsible for track the node

    // create a node
    public static void addelement(int data) {

        Node newNode = new Node();
        if (head == null) {
            newNode.data = data;
            head = newNode;
            newNode.next = head;
            return;

        }
        newNode.data = data;
        Node temp = head;
        while (temp.next != head) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.next = head;
        head = newNode;
    }

    // add element in last
    public static void addlast(int data) {
        Node newNode = new Node();
        if (head == null) {
            newNode.data = data;
            head = newNode;
            newNode.next = head;
            return;

        }
        newNode.data = data;
        Node temp = head;
        while (temp.next != head) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.next = head;

    }

    // delete element in first ele
    public static int deleteEle() {
        if (head == null) {
            System.out.println("Empty list");
            return Integer.MIN_VALUE;
        }
        if (head.next == head) {
            head = null;
            return Integer.MIN_VALUE;
        }

        Node temp = head;
        while (temp.next != head) {
            temp = temp.next;
        }
        int val = head.data;
        // Update links
        temp.next = head.next;
        head = head.next;
        return val;

    }
    public static int deleteLast(){
        if (head == null) {
            System.out.println("Empty list");
            return Integer.MIN_VALUE;
        }
        if (head.next == head) {
            head = null;
            return Integer.MIN_VALUE;
        }

        Node temp = head;
        while (temp.next.next != head) {
            temp = temp.next;
        }
        int val=temp.next.data;
        temp.next = head;
        return val;
    }



    // traverse
    public static void print() {
        Node temp = head;
        do {
            System.out.print(temp.data + "-> ");
            temp = temp.next;

        } while (temp != head);

    }

    public static void main(String[] args) {
        circularll cll = new circularll();
        cll.addelement(4);
        cll.addelement(5);
        cll.addelement(6);
        cll.addelement(9);
        cll.addelement(12);
        cll.addlast(14);
        print();
        System.out.println();
        System.out.println(cll.deleteEle());
        System.out.println(cll.deleteLast());
        print();
    }

}
