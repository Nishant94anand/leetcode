package leetCodeQuestionsPackage;

import java.util.ArrayList;
import java.util.List;

import binaryTreeUtilityPackage.BinaryTree;
import binaryTreeUtilityPackage.TreeNode;

/**
 * LeetCode Q145 - Binary Tree Postorder Traversal
 * ----------------------------------------
 *
 * Overview:
 *   Return binary-tree values in left subtree, right subtree, root order.
 *
 * Example:
 *   Tree [1,null,2,3] -> [3,2,1].
 *
 * Approach:
 *   Use recursive DFS; append each node only after visiting both children.
 *
 * Complexity:
 *   O(n) traversal time, O(h) recursion stack, plus O(n) output.
 *
 */

public class Q145_BinaryTreePostorderTraversal {

	public static void main(String[] args) throws Exception {
		Integer[] nums = new Integer[] { 1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9 };

		BinaryTree tree = new BinaryTree();

		tree.construct(nums);

		List<Integer> postorder = postorderTraversal(tree.root);

		System.out.println(postorder);

	}

	public static List<Integer> postorderTraversal(TreeNode root) {
		List<Integer> list = new ArrayList<>();

		postOrder(root, list);
		return list;
	}
	
	private static void postOrder(TreeNode node, List<Integer> list) {
		if (node != null) {
			postOrder(node.left, list);
			postOrder(node.right, list);
			list.add(node.val);
		}		
	}

}
