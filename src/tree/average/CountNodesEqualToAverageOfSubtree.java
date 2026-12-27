package tree.average;

// LeetCode 2265 · Count Nodes Equal to Average of Subtree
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
public class CountNodesEqualToAverageOfSubtree {
    private int count = 0;

    public int averageOfSubtree(TreeNode root) {
        postorder(root);
        return count;
    }

    private int[] postorder(TreeNode node) {
        if (node == null) {
            return new int[]{0, 0};
        }

        int[] left = postorder(node.left);
        int[] right = postorder(node.right);

        int sum = left[0] + right[0] + node.val;
        int nodeCount = left[1] + right[1] + 1;

        if (sum / nodeCount == node.val) {
            count++;
        }

        return new int[]{sum, nodeCount};
    }
}
