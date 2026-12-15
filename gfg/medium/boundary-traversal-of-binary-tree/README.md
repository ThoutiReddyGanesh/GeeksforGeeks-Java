# Tree Boundary Traversal

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a  **root** of a Binary Tree, return its boundary traversal in the following order:

- Left Boundary: The root (if it is not a leaf), followed by the non-leaf nodes on the path that starts at the left child of the root and moves down, preferring the left child over the right.
- Leaf Nodes: All leaf nodes from left to right, covering every leaf in the tree.
- Reverse Right Boundary: The non-leaf nodes on the path that starts at the right child of the root and moves down, preferring the right child over the left, added in reverse order.

 **Note:**  The root is included once, leaves are added separately to avoid repetition, and the right boundary follows traversal preference not the path from the rightmost leaf.

 **Examples:** 

```
Input: root = [1, 2, 3, 4, 5, 6, 7, N, N, 8, 9]
Output: [1, 2, 4, 8, 9, 6, 7, 3]
Explanation: 
Root: [1]
Left boundary: [2] 
Leaf nodes: [4, 8, 9, 6, 7] 
Right boundary: [3] 
Final traversal: [1, 2, 4, 8, 9, 6, 7, 3].

```

```
Input: root = [1, N, 2, N, 3, N, 4] 
Output: [1, 4, 3, 2]
Explanation:
Root: [1]
Left boundary: [] (as there is no left subtree)
Leaf nodes: [4]
Right boundary: [3, 2] (in reverse order)
Final traversal: [1, 4, 3, 2]

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T04:50:23.902Z  

```java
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



```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/boundary-traversal-of-binary-tree/1)