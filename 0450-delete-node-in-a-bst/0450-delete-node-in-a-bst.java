/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root ==null) return root;

        if(key<root.val){
            root.left = deleteNode(root.left , key);
        }
        else if(key> root.val){
            root.right = deleteNode(root.right , key);
        }
        else{
            if(root.left == null) return root.right;
            if(root.right == null) return root.left;

            //node with 2 children
            TreeNode next = smallest_right_subtree(root);
            root.val = next.val;
            root.right = deleteNode(root.right , next.val);
        }
        return root;
    }
    public TreeNode smallest_right_subtree(TreeNode curr){
        curr = curr.right;
        while(curr!=null && curr.left!=null){
            curr = curr.left;
        }
        return curr;
    }
}