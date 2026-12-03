//  public int rangeSumBST(TreeNode root, int low, int high) {
//         if (root == null)
//             return 0;
//         ArrayList<TreeNode> list = new ArrayList<>();
//         inorder(root, list);
//         int sum = 0;
//         for (TreeNode x : list) {
//             if (x.val >= low && x.val <= high) {
//                 sum += x.val;
//             }
//         }
//         return sum;
//     }

//     public static void inorder(TreeNode root, ArrayList<TreeNode> list) {
//         if (root == null)
//             return;
//         inorder(root.left, list);
//         list.add(root);
//         inorder(root.right, list);
//     }
class Solution {
    public int rangeSumBST(TreeNode root, int low, int high) {
        if(root==null)return 0;
        if(root.val<low){
            return rangeSumBST(root.right,low,high);
        }
        if(root.val>high){
            return rangeSumBST(root.left,low,high);
        }
        return root.val+rangeSumBST(root.left,low,high)+rangeSumBST(root.right,low,high);
    }
}