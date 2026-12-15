/* Structure of a Binary Tree node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    void left(Node root,ArrayList<Integer> al){
        if(root==null) return ;
        if(root.left==null && root.right==null) return ;
        al.add(root.data);
        if(root.left==null) left(root.right,al);
        left(root.left,al);
        }
    void leaf(Node root,ArrayList<Integer>al){
         if(root==null) return ;
        if(root.left==null && root.right==null) al.add(root.data);
        leaf(root.left,al);
        leaf(root.right,al);
    }
    void right(Node root,ArrayList<Integer> al){
        if(root==null) return ;
        if(root.left==null && root.right==null) return ;
        if(root.right==null) right(root.left,al);
        right(root.right,al);
        al.add(root.data);

        }
    public ArrayList<Integer> boundaryTraversal(Node root) {
        // code here
         ArrayList<Integer> al=new ArrayList<>();
         if(root==null) return al;
         if(root.left!=null || root.right!=null)
            al.add(root.data);

        left(root.left,al);
        leaf(root,al);
        right(root.right,al);
    return al;
    }
}


