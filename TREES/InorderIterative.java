package TREES;

import java.util.*;

public class InorderIterative {
    ArrayList<Integer> inOrder(Node root) { // Iterative
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Node> st = new Stack<>();
        Node curr = root;
        while(st.size()>0 || curr!=null){
            if(curr!=null){
                if(curr.left!=null){
                    st.push(curr);
                    curr = curr.left;
                }
                else{
                    ans.add(curr.val);
                    curr = curr.right;
                }
            }
            else{ // curr == null
                Node top = st.pop();
                ans.add(top.val);
                curr = top.right;
            }
        }
        return ans;
    }
}
