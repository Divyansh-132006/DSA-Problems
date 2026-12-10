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
    List<Integer> Value = new ArrayList<>();
    void fxn(TreeNode root){
        if(root == null) return;
        fxn(root.left);
        Value.add(root.val);
        fxn(root.right);
    }
    public List<Integer> inorderTraversal(TreeNode root) {
        fxn(root);
        return Value;
    }
}