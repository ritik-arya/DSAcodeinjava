package LinkedList;

public class linkedList {
       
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
        }
        newNode.next = head;
        head = newNode;
    }// tc O(1)

    public static void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }// tc O(1)

    // Add element in mid idx

    public static void addMid(int idx, int data) {
        // spacial case ye hoga ki like
        if (idx == 0) {
            Addfirst(data);
            return;
        }
        Node newnNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;
        while (i < idx-1 && temp!=null) {
            temp = temp.next;
            i++;
        }
        newnNode.next = temp.next;
        temp.next = newnNode;

    }// tc O(n)

    public static void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ->");
            temp = temp.next;
        }
        System.out.print("null");

    }// // tc O(n)

    public static void main(String[] args) {
        linkedList ll = new linkedList();
        ll.Addfirst(3);
        ll.addLast(5);
        ll.addLast(6);
        ll.addLast(8);
        ll.addLast(10);
        ll.addLast(45);
        linkedList.addMid(3, 1);
         print();
         System.out.println();
         System.out.println(size);
      
    }

}
