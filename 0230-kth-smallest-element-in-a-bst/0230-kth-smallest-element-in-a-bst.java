class Solution {
    public int kthSmallest(TreeNode root, int k) {
        ArrayList<TreeNode>res=new ArrayList<>();
        inorder(root,res);
        return res.get(k-1).val;
    }
    public static void inorder(TreeNode root,ArrayList<TreeNode>res){
        if(root==null)return ;
        inorder(root.left,res);
        res.add(root);
        inorder(root.right,res);
    }
}