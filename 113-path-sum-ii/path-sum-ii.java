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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> output = new ArrayList<>();
        fxn(root, targetSum, 0, output, new ArrayList<>());
        return output;
    }
    void fxn(TreeNode root, int targetSum, int currentSum, List<List<Integer>> output, List<Integer> currentPath) {
        if (root == null) return;
        currentSum += root.val;
        currentPath.add(root.val);
        if (root.left == null && root.right == null && currentSum == targetSum) {
            output.add(new ArrayList<>(currentPath));
        }
        fxn(root.left, targetSum, currentSum, output, currentPath);
        fxn(root.right, targetSum, currentSum, output, currentPath);
        currentPath.remove(currentPath.size() - 1);
    }
}