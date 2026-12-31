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
    TreeNode pre = null;
    TreeNode first = null;
    TreeNode second = null;
    void fxn(TreeNode root) {
        if (root == null) return;
        fxn(root.left);
        if (pre != null && pre.val > root.val) {

            if (first == null) {
                first = pre;
            }
            second = root;
        }
        pre = root;
        fxn(root.right);
    }

    public void recoverTree(TreeNode root) {
        fxn(root);
        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }
}
