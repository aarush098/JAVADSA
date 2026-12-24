package LINKEDLIST;

public class Implementation {

    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    } 

    public static class LinkedList{
       Node head=null;
       Node tail=null;
       int size=0;
       void insertAtEnd(int val){
        Node temp=new Node(val);
       if(head==null){
        head=temp;
        tail=temp;
       }
       else{
        tail.next=temp;
       }
       tail=temp;
       size++;
       }

       // insert At beginning method 
       void insertAtHead(int val){
        Node temp=new Node(val);
        if(head==null){ // empty list
            head=tail=temp;
        }
        else{ // non empty list
            temp.next=head;
            head=temp;
           }
           size++;
        }

        // insert method
        void insertAt(int idx, int val){
            Node t=new Node(val);
            Node temp=head;
            if(idx==size){
                insertAtEnd(val);
                return;
            }
            else if(idx==0){
                insertAtHead(val);
                return;
            }
            else if(idx<0 || idx>size){
                System.out.println("wrong index");
                return;
            }
            for(int i=1; i<=idx-1; i++){
                temp=temp.next;
            }
            t.next=temp.next;
            temp.next=t;
            size++;
        }
        int getAt(int idx){
            if(idx<0 || idx>size){
                System.out.println("wrong index");
                return -1;
            }
            Node temp=head;
            for(int i=0; i<=idx; i++){
                temp=temp.next;
            }
            return temp.data;
        }

        void deleteAt(int idx){
            if(idx==0){
                head=head.next;// esse head bhi update hogya hai aur deletion bhi sahi hua hai
                size--;
                return;
            }
            Node temp=head;
            for(int i=1; i<=idx-1; i++){
                temp=temp.next;
            }
            temp.next=temp.next.next;
            tail=temp;
            size--;
        }

       // ye wala head local variable hai
       void display(){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
       }


       //ess function ki abb hme jarurat hi nhi padegi size++ use karne ke baad
    //    int size(){
    //      Node temp=head;
    //      int count=0;
    //      while(temp!=null){
    //         count++;
    //         temp=temp.next;
    //      }
    //      return count;
    //    }
    }
    public static void main(String[] args) {
        LinkedList ll=new LinkedList();
        ll.insertAtEnd(4); // 4
        ll.display();
        ll.insertAtEnd(5); // 4 5
        ll.display();

        // System.out.println();
        // System.out.println(ll.size());

        ll.insertAtEnd(12);
        ll.display();
        ll.insertAtHead(13); // 13->4->5->12 
        ll.display();
        ll.insertAt(2,10); // 13->4->10->5->12
        ll.display();
        ll.insertAt(4,10); // 13->4->5->12->10
        ll.display();
        ll.insertAt(0,16); // 100->13->4->5->12->10
        ll.display();
        ll.deleteAt(5);
        ll.display();
        System.out.println(ll.tail.data);
        //System.out.println(ll.getAt(3));
        //eske aage kabhi bhi function nhi lagate kyuki ye sirf attributes hai sirf ll.size likh dete hai
        System.out.println(ll.size);
    }
}
