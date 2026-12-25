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
    public int treeHeight(TreeNode root){
        int maxleft=-1,maxright=-1;
        if(root==null)return 0;
        maxleft=Math.max(maxleft,treeHeight(root.left));
        if(maxleft==-1)return -1;
        maxright=Math.max(maxright,treeHeight(root.right));
        if(maxright==-1)return -1;
        if(Math.abs(maxleft-maxright)>1){
            return -1;
        }
        return Math.max(maxleft,maxright)+1;
    }
    public boolean isBalanced(TreeNode root) {
        int height=treeHeight(root);
        if(height==-1)return false;
        return true;
    }
}