package LINKEDLIST;

public class DeleteNodeInALinkedList {
    public void deleteNode(Node target) {
        target.val = target.next.val;
        target.next = target.next.next;
    }
}
