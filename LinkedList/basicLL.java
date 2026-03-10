package LinkedList;

public class basicLL {

    // create a node
    public static class Node {// this is like a node

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            next = null;
        }

    }

    public static Node head;
    public static Node tail;

    // add first number in linked list

    public static void addFirst(int number) {
        // cerate a node
        Node newNode = new Node(number);

        if (head == null) {
            head = tail = null;
            return;
        }

        // link -> newnode=head;
        newNode.next = head;

        // now make head point
        head = newNode;

    }
    public static void addLast(int num){
        Node newNode= new Node(num);

        if(head==null){
            head=tail=null;
            return;
        }

        tail.next=newNode;
        tail=newNode;
    }

    public static void main(String[] args) {

        basicLL ll = new basicLL();
        ll.addFirst(3);
        ll.addLast(5);

    }

}
