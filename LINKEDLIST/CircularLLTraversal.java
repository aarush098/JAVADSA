package LINKEDLIST;

public class CircularLLTraversal {

    void printList(Node head) {

        if (head == null) return;

        Node temp = head;

        do {
            System.out.print(temp.val+ " ");
            temp = temp.next;
        } while (temp != head);
    }
}
