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
    int res =0;
    int fxn(TreeNode root){
        if(root == null) return 0;
        int l = fxn(root.left);
        int r = fxn(root.right);
        res = Math.max(l+r, res);
        return 1+ Math.max(l, r);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        fxn(root);
        return res;
    }
}