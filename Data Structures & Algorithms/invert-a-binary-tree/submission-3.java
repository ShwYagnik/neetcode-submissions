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
    public TreeNode invertTree(TreeNode root) {
        if(root==null) return root;
        invertTreeMetho(root);
        return root;
    }
    public void invertTreeMetho(TreeNode node){
        if(node.left==null && node.right==null) return;
        if(node.left!=null) invertTreeMetho(node.left);
        if(node.right!=null) invertTreeMetho(node.right);
        TreeNode temp = node.right;
        node.right=node.left;
        node.left = temp;
    }
}
