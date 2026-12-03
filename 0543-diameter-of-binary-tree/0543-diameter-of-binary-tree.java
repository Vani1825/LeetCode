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
    int d=0;
    public int depth(TreeNode root){
        if(root==null)return 0;
        int hleft=depth(root.left);
        int hright=depth(root.right);
        d=Math.max(d,hleft+hright);
        return 1+Math.max(hleft,hright);
    }
    public int diameterOfBinaryTree(TreeNode root) {
       depth(root);
        return d;
    }
}