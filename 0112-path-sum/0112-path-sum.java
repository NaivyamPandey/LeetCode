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

    public boolean pathSum(TreeNode root, int targetSum) {
        if(root.left == null && root.right == null){
            targetSum -= root.val;
            if(targetSum == 0) return true;
            return false;
        }
        boolean leftres = false;
        boolean rightres = false;
        if(root.left != null){
            leftres = pathSum(root.left, targetSum - root.val);
        }
        
        if(root.right != null){
            rightres = pathSum(root.right, targetSum - root.val);
        }

        return leftres || rightres;
    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null) return false;

        return pathSum(root, targetSum);
    }
}