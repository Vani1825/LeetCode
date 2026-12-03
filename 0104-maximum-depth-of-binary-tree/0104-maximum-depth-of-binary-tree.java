class Solution {
    public int maxDepth(TreeNode root) {
        if(root==null)return 0;
        int hleft=maxDepth(root.left);
        int hright=maxDepth(root.right);
        return 1+Math.max(hleft,hright);
    }
}