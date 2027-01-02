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
    public void addPath(TreeNode root, int targetSum,List<List<Integer>> list,List<Integer> result,int sum){
        if(root==null) return;
        result.add(root.val);
        sum+=root.val;

        if(root.left==null && root.right==null && sum==targetSum) 
        list.add(new ArrayList<>(result));

        addPath(root.left,targetSum,list,result,sum);
        addPath(root.right,targetSum,list,result,sum);
        
        result.remove(result.size()-1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> list=new ArrayList<>();
        List<Integer> result=new ArrayList<>();
        addPath(root,targetSum,list,result,0);
        return list;
    }
}