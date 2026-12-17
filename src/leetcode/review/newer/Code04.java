package leetcode.review.newer;

public class Code04 {
    public boolean checkTree(TreeNode root) {
        return root != null && (root.val == root.left.val + root.right.val);
    }

    /**
     * 现在把题目扩展一下：设二叉树上有 n 个节点（n≥3），且每个节点都有 0 或 2 个儿子。要求判断除了叶子节点，是否每个节点的值都等于其左右儿子的节点值之和。
     *
     */
    public boolean checkTree2(TreeNode root) {
        if (root.left == null && root.right == null) {
            return true;
        }
        if (root.left == null) {
            return root.val == root.right.val;
        }
        if (root.right == null) {
            return root.val == root.left.val;
        }
        return checkTree2(root.left) && checkTree2(root.right);
    }
}
