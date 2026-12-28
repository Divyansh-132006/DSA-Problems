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
    boolean fxn(TreeNode leftroot, TreeNode rightroot){
      if(leftroot == null && rightroot == null) return true;
      if(leftroot == null || rightroot == null) return false;
      if(leftroot.val != rightroot.val) return false;
      return fxn(leftroot.left, rightroot.right) && fxn(leftroot.right, rightroot.left);
    }
    public boolean isSymmetric(TreeNode root) {
        if(root == null) return true;
        return fxn(root.left, root.right);
    }
}