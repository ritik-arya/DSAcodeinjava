package LinkedList.Assignment;

public class evenOddLL {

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

    public static void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ->");
            temp = temp.next;
        }
        System.out.println("null");

    }// // tc O(n)

    public static Node evenOddLinkedList() {
        Node temp = head;
        Node even_H, even_E;
        Node odd_H, odd_E;
        even_H = even_E = null;
        odd_H = odd_E = null;

        while (temp != null) {
            if (temp.data % 2 == 0) {
                if (even_H == null) {
                    even_H = even_E = temp;
                } else {
                    even_E.next = temp;
                    even_E = even_E.next;
                }
            } else {
                if (odd_H == null) {
                    odd_H = odd_E = temp;
                } else {
                    odd_E.next = temp;
                    odd_E = odd_E.next;
                }
            }
            temp = temp.next;
        }

        if (even_H != null) {
            even_E.next = null;
        } else {
            head = odd_H;
            return head;
        }
        if (odd_H == null) {
            odd_E.next = null;
        } else {
            head = even_H;
            return head;
        }
        even_E.next = odd_H;
        head = even_H;
        return head;

    }



    public static void main(String[] args) {
        evenOddLL ll = new evenOddLL();
        // ll.Addfirst(10);
        ll.Addfirst(9);
        // ll.Addfirst(8);
        ll.Addfirst(7);
        // ll.Addfirst(6);
        ll.Addfirst(5);
        // ll.Addfirst(4);
        ll.Addfirst(3);
        // ll.Addfirst(2);
        ll.Addfirst(1);
        ll.print();
        ll.evenOddLinkedList();
        ll.print();
    }

}
