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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null) return false;
        int[] sum = new int[1];
        if(isSum(root,sum,targetSum)) return true;

        return false;
    }
    public boolean isSum(TreeNode Node,int[] sum,int targetSum){
        if(Node == null){
            return false;
        }
        sum[0]+=Node.val;
        if(Node.right == null && Node.left == null) {
            if(sum[0]==targetSum) return true;
        }
        if(isSum(Node.left,sum,targetSum)) return true;
        if(isSum(Node.right,sum,targetSum)) return true;

        sum[0]-=Node.val;
        return false;
    }
}