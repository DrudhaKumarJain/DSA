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
     private boolean postorder(TreeNode root, List<Integer> result) {
        if (root == null) {
            return true;
        }
        boolean left=postorder(root.left, result);
        boolean right=postorder(root.right, result);
        if(left==true&&right==true) {
            result.add(root.val);
        }
        return false;
    }
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> result1=new ArrayList<>();
        postorder(root1,result1);
        List<Integer> result2=new ArrayList<>();
        postorder(root2,result2);
        if(result1.equals(result2)) return true;
        return false;
    }
}