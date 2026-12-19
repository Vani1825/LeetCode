class Solution {
    List<List<Integer>>result=new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int target) {
        List<Integer>path=new ArrayList<>();
        help(root,path,target);
        return result;
    }
    public  void help(TreeNode root,List<Integer>path,int target){
        if(root==null)return ;
        path.add(root.val);
        target-=root.val;
        if(root.left==null && root.right==null && target==0){
            result.add(new ArrayList<>(path));
        }
        help(root.left,path,target);
        help(root.right,path,target);
        path.remove(path.size()-1);
    }
}