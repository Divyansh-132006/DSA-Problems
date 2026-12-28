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
     int maxsum = Integer.MIN_VALUE;
    int fxn(TreeNode root){
        if(root == null) return 0;
        int left = Math.max(0, fxn(root.left));
        int right = Math.max(0, fxn(root.right));
        int totalsum = root.val + left+right;
        maxsum = Math.max(maxsum, totalsum);
        return root.val+Math.max(left, right);
    }
    public int maxPathSum(TreeNode root) {
        fxn(root);
        return maxsum;
    }
}