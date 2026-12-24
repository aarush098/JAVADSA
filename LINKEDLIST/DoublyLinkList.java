package LINKEDLIST;

public class DoublyLinkList {
    public static class Node{
        int val;
        Node next;
        Node prev;
        Node(int val){
            this.val=val;
        }
    }

    // 1
    public static void display(Node head) {
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }

    // 2
    public static void displayrev(Node tail) {
        Node temp=tail;
        while(temp!=null){
            System.out.println(temp.val+" ");
            temp=temp.prev; 
        }
        System.out.println();
    }

    //3
    public static void display2(Node random) {
        Node temp=random;
        // move this temp backwords to the head
        while(temp.prev!=null){
            temp=temp.prev;
        }
        // now temp is at head
        // print the list
        while(temp!=null){
            System.out.println(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }

    // 4
    public static Node insertionAtHead(Node head, int x){
        Node t=new Node(x);
        t.next=head;
        if(head!=null){
           head.prev=t; 
        }
        head=t;
        return head;
    }

    // 5
    public static void insertAtTail(Node head, int x){
       Node temp=head;
       // temp ko tail tak leke jaate hai
       while(temp.next!=null){
        temp=temp.next;
       }
       Node t=new Node(x);
       temp.next=t;
       t.prev=temp;

    }

    // 6
    public static void insertAtIdx(Node head, int idx, int x){
        Node s=head;
        for(int i=1; i<=idx-1; i++){
            s=s.next;
        }
        // s is at idx-1 position
        Node r=s.next;
        Node t=new Node(x);
        // s t r 
        s.next=t;
        t.prev=s;
        t.next=r;
        r.prev=t;
    }
    public static void main(String[] args) {
        // 4 10 2 99 13
        Node a=new Node(4);
        Node b=new Node(10);
        Node c=new Node(2);
        Node d=new Node(99);
        Node e=new Node(13);
        a.prev=null;
        a.next=b;
        b.prev=a;
        b.next=c;
        c.prev=b;
        c.next=d;
        d.prev=c;
        d.next=e;
        e.prev=d;
        e.next=null;
        display(a);
        insertAtTail(a,90);
        display(a);

        // 4 10 2 99 13 90
        insertAtIdx(a,3,56);
        display(a); 

        // displayrev(e);

        // display2(c);
        
        // Node newHead=insertionAtHead(a,35);
        // display(newHead);

    }
}
