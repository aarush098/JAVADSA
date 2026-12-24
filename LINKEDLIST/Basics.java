package LINKEDLIST;

public class Basics { 

    public static void insertAtEnd(Node head, int val){
       Node temp=new Node(val);
       Node t=head;
       while(t.next!=null){
        t=t.next;
       }
       t.next=temp;
    }

    public static void displayr(Node head){
        if(head==null) return;
        System.out.println(head.data+" ");
        displayr(head.next);
    } 


    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }


    public static int length(Node head){
        int count=0;
        while(head!=null){
            count++;
            head=head.next;
        }
        return count;
    } 


    public static class Node{
        int data; // vlaue
        Node next; // address of next node
        Node(int data){
            this.data=data;
        }
    }
    public static void main(String[] args) {
        Node a=new Node(5);
        // System.out.println(a.next);
        Node b=new Node(5);
        Node c=new Node(3);
        Node d=new Node(9);
        Node e=new Node(8);
        Node f=new Node(16);
        // 5 3 9 8 16
        a.next=b; // 5->3  9 8 16
        b.next=c; // 5->3->9 8 16
        c.next=d; // 5->3->9->8 16
        d.next=e; // 5->3->9->8->16
        //e.next=f;
        insertAtEnd(a,87);
        display(a);
        

        // Node temp=a;
        // while(temp!=null){ // printing the list
        //     System.out.print(temp.data+" ");
        //     temp=temp.next;
        // }


    }
}
