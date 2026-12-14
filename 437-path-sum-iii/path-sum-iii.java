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
    int ans =0;
    void fxn(TreeNode root, int target, long sum){
        if(root == null ) return;
        sum += root.val;
        if(sum == target) ans++;
        fxn(root.left, target, sum);
        fxn(root.right, target, sum);
        
    }
    public int pathSum(TreeNode root, int targetSum) {
       if(root == null ) return 0;
       Stack<TreeNode> st = new Stack<>();
       st.push(root);

       while(!st.isEmpty()){
        TreeNode node = st.pop();
        fxn(node, targetSum, 0);
        if(node.left != null){
            st.push(node.left);
        }
        if(node.right != null){
            st.push(node.right);
        }
    }
       return ans;
    }
}