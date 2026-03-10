package LinkedList.circularLL;

public class doublecercularLL {

    public static class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;

        }
    }

    public static Node head;

    // add element
    public static void addfirstEle(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            newNode.next = head;
            newNode.prev = head;
            return;
        }

        Node temp = head;
        while (temp.next != head) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.next = head;
        newNode.prev = temp;
        head.prev = newNode;
        head = newNode;

    }

    // traverse each node
    public static void print() {
        Node temp = head;
        do {
            System.out.print(temp.data + " ->");
            temp = temp.next;

        } while (temp != head);
    }

    public static void main(String[] args) {
       doublecercularLL dll= new  doublecercularLL();
       dll.addfirstEle(4);
       dll.addfirstEle(6);
       dll.addfirstEle(8);
       dll.addfirstEle(2);
       dll.addfirstEle(9);
       dll.addfirstEle(12);
       dll.print();
    }

}
