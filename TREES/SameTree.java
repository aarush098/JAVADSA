package TREES;

public class SameTree {
    //     0      0        Not Same
    //    /        \
    //   0          0
    boolean isIdentical(Node p, Node q) {
        if(p==null && q==null) return true;
        if(p==null || q==null) return false;
        if(p.val != q.val) return false;
        return isIdentical(p.left,q.left) && isIdentical(p.right,q.right);
    }
}
