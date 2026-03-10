package LinkedList;
public class findKey {

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;

        }
    }

    public static Node head;
    public static Node tail;

    public static void addLast(int data) {
        Node newnode = new Node(data);
        if (head == null) {
            head = tail = newnode;
            return;
        }
        tail.next = newnode;
        tail = newnode;
    }

    public static void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.print("null");
    }

    // i do search key present or not
    static int searchKey(int key) {
        Node temp = head;
        int i = 0;
        while (temp != null) {
            if (temp.data == key) {
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }// TC is O(n)

    // if i search recursivlly
    public static int reccSerch(Node head, int key) {
        // base case
        if (head == null) {
            return -1;

        }
        if (head.data == key) {
            return 0;
        }

        int idx = reccSerch(head.next, key);
        if (idx == -1) {
            return -1;
        }
        return idx + 1;

    }//TC =O(n)

    public static void reversList(){
        Node prev=null;
        Node curr=tail=head;
        Node next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;
    }
    // delete lastend  nth element
    public static void deleteNthEle(int n){
       int sz=0;
        Node temp=head;
        while(temp!=null){
            sz++;
            temp=temp.next;
        }
        // spacial case 
        if(n==sz){
            head=head.next;
            return;
        }
        int i=1;
        int itoFind=sz-n;
        Node prev=head;
        while(i<itoFind){
            prev=prev.next;
            i++;
        }
        prev.next=prev.next.next;

    }

    public static void main(String[] args) {
        findKey ll = new findKey();
        ll.addLast(4);
        ll.addLast(5);
        ll.addLast(6);
        ll.addLast(9);
        ll.addLast(10);
        ll.addLast(14);
        ll.addLast(46);
        ll.addLast(29);
        // ll.print();
        // System.out.println();
        // System.out.println(searchKey(2));
        // System.out.println(searchKey(6));
        // System.out.println(reccSerch(head, 5));
        // System.out.println(reccSerch(head, 7));
        // System.out.println(reccSerch(head, 10));
    //     ll.reversList();
    //    ll. print();
    ll.deleteNthEle(4);
    ll.print();
    }

}
