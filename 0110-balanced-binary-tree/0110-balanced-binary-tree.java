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
    public boolean isBalanced(TreeNode root){
        boolean[] d = new boolean[1];
        d[0] = true;
        dfs(root,d);
        return d[0];
    }
    public int dfs(TreeNode node, boolean[]d){

        if(node == null) return 0;
        int ld = dfs(node.left,d);
        int rd = dfs(node.right,d);

        if(ld+1 < rd || rd +1 <ld){
            d[0] = false;
        }

        return Math.max(ld,rd)+1;
    }
}