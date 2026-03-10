package LinkedList.DoublyLL;

public class doubleLL {

    // create a node for doubly LinkedList

    public static class Node {

        int data;// its responsible for store data;
        Node next;// its responsible for store next pointer
        Node prev;// its responsible for store previouse pointer

        // construtor

        public Node(int data) {

            this.data = data;
            this.prev = this.next = null;

        }
    }

    // tracking pointer
    public static Node head;
    public static Node tail;
    public static int size;

    // Add data first in Dll
    public static void Addfirst(int data) {

        // create a node
        Node newNode = new Node(data);
        size++;
        // special condition
        if (head == null) {
            head = tail = newNode;
            return;
        }
        // link node to head node
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    // Add last node
    public static void addlast(int data) {
        // create a node
        Node newnode = new Node(data);
        size++;

        // special condition
        if (head == null) {
            head = tail = newnode;
            return;
        }
        tail.next = newnode;
        newnode.prev = tail;
        tail = newnode;
    }

    // add element in nth position

    public static void addNthPosithion(int data, int idx) {
        // create a node
        Node newnode = new Node(data);
        size++;
        // special condition
        if (head == null) {
            head = tail = newnode;
            return;
        }
        int i = 0;
        Node temp = head;
        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }
        Node next = temp.next;
        // now insert ith position
        temp.next = newnode;
        newnode.prev = temp;
        newnode.next = next;
        next.prev = newnode;

    }

    // add end of ith position

    public static void endOfIthPos(int data, int idx) {

        if (idx <= 0) {
            System.out.println("Invalid index");
            return;
        }
        // create an Node

        Node newnode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newnode;
            return;
        }

        Node temp = tail;
        int i = 1;
        while (i < idx && temp != null) {
            temp = temp.prev;
            i++;
        }

        if (temp == null) {
            System.out.println("Index out of range");
            return;
        }

        Node prevNode = temp.prev;
        newnode.next = temp;
        temp.prev = newnode;
        prevNode.next = newnode;

        if (prevNode != null) {
            prevNode.next = newnode;
        } else {
            head = newnode; // inserting at head
        }
    }

    // delete first node in list

    public static void deleteFirst() {
        // special condiition
        if (head == null) {
            System.out.println("No any list");
            return;
        }
        if (head.next == null && head.prev == null) {
            head = tail = null;
            return;
        }

        head = head.next;
        head.prev = null;// TC => O(1)
    }

    public static int deletelast() {
        // special condiition
        if (head == null) {
            System.out.println("No any list");
            return -1;
        }
        if (head.next == null && head.prev == null) {
            head = tail = null;
            return -1;
        }
        int val = tail.data;
        tail = tail.prev;
        tail.next = null;
        return val;
    }

    // delete ith position

    public static int deleteNthpos(int n) {

        if (size == 0) {
            System.out.println("No any list");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }

        Node temp = head;
        int i = 1;
        while (i < n - 1 && temp != null) {
            temp = temp.next;
            i++;
        }
        if (temp == null) {
            System.out.println("Index out of range");
            return Integer.MIN_VALUE;
        }
        Node nextNode = temp.next.next;
        int val = temp.next.data;
        temp.next = nextNode;
        nextNode.prev = temp;
        size--;
        return val;
    }

    public static Node mid(Node Head) {

        // slow-fast approch
        Node slow = Head;
        Node fast = Head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;// +1
            fast = fast.next.next;// +2
        }
        return slow;

    }

    // i apply to binary serch in linked list

    public static boolean binarySearch(int target) {

        while (head != null) {

            // mid
            Node mid = mid(head);

            // check get data or not
            if (mid.data == target) {

                return true;

            }

            // if not then deside move left or right on the bases of value
            if (mid.data < target) {
                head = mid.next;
                head.prev = null;
            } else {
                Node prevNode = mid.prev;
                mid.prev = null;
                prevNode.next = null;
            }
        }
        return false;
    }

    public static Node reverse() {
        // its will just 3var 5 steps
        Node prev = null;
        Node curr = head;
        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            curr.prev = next;
            prev = curr;
            curr = next;
        }
        return prev;

    }

    // travesing Dll
    public static void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "<->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        doubleLL ll = new doubleLL();
        ll.addlast(3);
        ll.addlast(4);
        ll.addlast(6);
        ll.addlast(9);
        ll.addlast(12);
        ll.addlast(28);
        ll.addlast(33);
        ll.addlast(35);
        ll.addlast(45);
        // ll.addlast(10);
        // ll.addNthPosithion(15, 3);
        // ll.endOfIthPos(25, 2);

        // ll.print();
        // // ll.deleteFirst();
        // // System.out.println(ll.deletelast());
        // System.out.println(deleteNthpos(4));
        // ll.print();
        // ll.print();
        // System.out.println(binarySearch());
          ll.print();
          head=reverse();
          ll.print();
    }

}
