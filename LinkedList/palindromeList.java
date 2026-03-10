package LinkedList;

public class palindromeList {
    public static class Node {
        int data;
        Node next;

        // constructor
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    // addlast element in th list
    public static void addlist(int data) {
        // create node
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;

    }

    // find mid element By slow-fast approch
    public static Node findMid(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static Node reversList(Node head) {// is brraks in mid point
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public static void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // now we check the list is palindrome or not
    public static boolean checkPalindrome(Node head) {

        // step1 -> we find the mid element
        Node mid = findMid(head);

        // step2 -> revers list at mid to last element
        Node right = reversList(mid);

        // step3 -> check left and right if equal or Not
        Node left = head;

        while (right != null) {
            if (left.data != right.data) {
                return false;

            }
            left = left.next;
            right = right.next;
        }
        return true;
    }

    public static void main(String[] args) {
        palindromeList ll = new palindromeList();
        ll.addlist(1);
        ll.addlist(2);
        // ll.addlist(4);
        ll.addlist(3);
        ll.addlist(2);
        ll.addlist(1);
       
      
        print();
        System.out.println(checkPalindrome(head));
        System.out.println(findMid(head).data);
    }

}
