package LinkedList.Assignment;

public class YshapList {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    // mujhe ye batana hai ki ye sab kis point per meet kar rahe hai

    public static Node getPoint(Node list1, Node list2) {
        Node t2 = list2;
        while (t2 != null) {
            Node t1 = list1;
            while (t1 != null) {
                if (t2 == t1) {
                    return t1;
                }
                t1 = t1.next;
            }
            t2 = t2.next;
        }
        return null;

    }

    // two pointer approch
    public static Node GetPoint(Node list1, Node list2) {
        Node x = list1;
        Node y = list2;
        // go untill Both node are same Or equal
        while (x != y) {
            x = (x == null) ? list2 : x.next;
            y = (y == null) ? list1 : y.next;
        }
        return x;
    }

    public static void print(Node list) {
        Node temp = list;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Node list1 = null;
        list1 = new Node(4);
        list1.next = new Node(5);
        list1.next.next = new Node(6);
        list1.next.next.next = new Node(7);
        Node list2 = null;
        list2 = new Node(1);
        list2.next = new Node(2);
        list2.next.next = new Node(3);
        list2.next.next.next = list1.next;
        
        print(list1);
        print(list2);
        // Node res = getPoint(list1, list2);
        Node result = GetPoint(list1, list2);

        if (result == null) {
            System.out.println("No any point");
        } else {
            System.out.println("meet pointer is   : " + result.data);
        }

    }

}
