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
    public int diameterOfBinaryTree(TreeNode root) {
        int[] d = new int[1];
        dfs(root,d);
        return d[0];
    }
    public int dfs(TreeNode node, int[]d){

        if(node == null) return 0;
        int ld = dfs(node.left,d);
        int rd = dfs(node.right,d);

        d[0] = Math.max(ld+rd,d[0]);

        return Math.max(ld,rd)+1;
    }
}