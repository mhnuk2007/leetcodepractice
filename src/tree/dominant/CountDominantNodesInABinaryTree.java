package tree.dominant;

// LeetCode 3997 · Count Dominant Nodes in a Binary Tree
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
public class CountDominantNodesInABinaryTree {
    private int count;
    public int countDominantNodes(TreeNode root) {

        dfs(root);
        return count;

    }

    private int dfs(TreeNode node){
        if (node == null) return Integer.MIN_VALUE;

        int leftMax = dfs(node.left);
        int rightMax = dfs(node.right);
        int subtreeMax = Math.max(node.val, Math.max(leftMax, rightMax));

        if (node.val == subtreeMax) {
            count++;
        }

        return subtreeMax;
    }
}
