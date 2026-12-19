class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {
       return help(root,targetSum); 
    }
    public boolean help(TreeNode root,int target){
            if(root==null)return false;
            target-=root.val;
            if(root.left==null && root.right==null && target==0)return true;
            if(help(root.left,target)||help(root.right,target))return true;
        return false;            
    }
}