package LinkedList.Assignment;

public class Q2 {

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

    public static void Rookie(int M, int N) {
        Node temp = head;

        while (temp != null) {
            int i = 1;
            while (i < M) {
                temp = temp.next;
                i++;

            }
            Node delete = temp;
            int j = 1;
            while (j <= N) {
                delete = delete.next;
                j++;
            }
            temp.next = delete.next;
            temp = temp.next;
        }
    }

    // Q3
    // swaping
    public static Node SwapingTwoNode(int x, int y) {
        Node prevX = null, currX = head;
        while (currX != null && currX.data != x) {
            prevX = currX;
            currX = currX.next;
        }
        Node prevY=null,currY=head;
        while(currY!=null&& currY.data!=y){
            prevY=currY;
            currY=currY.next;
        }
             //ager node nahi mila
        if(currX==null || currY==null){
            return head;
        }
        //previous link check karo
        if(prevX!=null){
            prevX.next=currY;

        }
        else{
            head=currY;
        }
        if(prevY!=null){
            prevY.next=currX;
        }else{
            head=currX;
        }
        // next pointer swaping 
        Node temp=currX.next;
        currX.next=currY.next;
        currY.next=temp;

        return head;


    }

    public static void main(String[] args) {
        Q2 ll = new Q2();
        // ll.Addfirst(10);
        // ll.Addfirst(9);
        // ll.Addfirst(8);
        // ll.Addfirst(7);
        // ll.Addfirst(6);
        // ll.Addfirst(5);
        ll.Addfirst(4);
        ll.Addfirst(3);
        ll.Addfirst(2);
        ll.Addfirst(1);
        ll.print();
        // ll.Rookie(3, 2);
        ll.SwapingTwoNode(2, 4);
        ll.print();
    }

}
