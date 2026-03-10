package LinkedList;

public class removeElement {

    // create node
    public static class Node {
        int data;
        Node next;

        // constructor
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // tracking pointer
    public static Node head;
    public static Node tail;
    public static int size;

    // add first element
    public static void Addfirst(int data) {
        // create node
        Node newnode = new Node(data);
        size++;
        // special case
        if (head == null) {
            head = tail = newnode;
            return;
        }
        newnode.next = head;
        head = newnode;

    }

    public static void print(){
        // special case 
        if(head==null){
            System.out.println("Empaty Linkedlist");
        }
        Node temp=head;
     
        while(temp!=null){
            System.out.print(temp.data+"  ");
            temp=temp.next;
        }
        System.out.print("null");
    }
    // for delete first element
    public static int  removeE(){
        int val=head.data;
        head=head.next;
        return val;  
    }
    public static int removeLast(){
        if(size==0){
            System.out.println("LL is Empty");
            return Integer.MIN_VALUE;
        }else if(size==1){
                int val =head.data;
                head=tail=null;
                size=0;
                return val;
        }
        Node prev=head;
        for (int i = 0; i <size-2; i++) {
                 prev=prev.next;
        }
        int val=prev.next.data;
        prev.next=null;
        tail=prev;
        size--;
        return val;


    }
    // find mid 
    public static int mid(Node head){
        Node slow=head;
        Node fast=head;
          int i=0;
        while(fast.next!=null&& fast.next.next!=null){
              slow=slow.next;
              fast=fast.next.next;
              i++;
        }
         return slow.data;
    }

    public static void main(String[] args) {
      removeElement ll= new removeElement();
      ll.Addfirst(4);
      ll.Addfirst(5);
      ll.Addfirst(8);
      ll.Addfirst(10);
     
      print();
      System.out.println();
      System.out.println(size);
    
       System.out.println(mid(head));
    //   removeLast();
    //   print();
    }

}
