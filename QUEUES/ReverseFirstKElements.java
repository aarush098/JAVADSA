package QUEUES;
import java.util.*;

public class ReverseFirstKElements {
    public static void main(String[] args) {
        Queue<Integer> q=new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        int k=4;
        System.out.println("Original Queue:"+q);
        Stack<Integer> st=new Stack<>();
        // First k elements stack me daalo
        for(int i=0; i<k; i++){
            st.push(q.remove());
        }
        // Stack se nikal kar queue me daalo
        while(st.size()>0){
            q.add(st.pop());
        }
        // Remaining elements ko correct position par lao
        int rem=q.size()-k;
        for(int i=0; i<rem; i++){
            q.add(q.remove());
        }
        System.out.println("After Reversing First"+k+"Elements:"+q);
    }
}
