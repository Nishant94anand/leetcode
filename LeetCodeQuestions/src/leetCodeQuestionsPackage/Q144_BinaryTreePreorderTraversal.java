package leetCodeQuestionsPackage;

import java.util.ArrayList;
import java.util.List;

import binaryTreeUtilityPackage.BinaryTree;
import binaryTreeUtilityPackage.TreeNode;

/**
 * LeetCode Q144 - Binary Tree Preorder Traversal
 * ----------------------------------------
 *
 * Overview:
 *   Return preorder values from a binary tree: root, then left subtree, then right.
 *
 * Example:
 *   Tree [1,null,2,3] -> [1,2,3].
 *
 * Approach:
 *   Use recursive DFS; append the current node before visiting left and right children.
 *
 * Complexity:
 *   O(n) traversal time, O(h) recursion stack, plus O(n) output; h is tree height.
 *
 */

public class Q144_BinaryTreePreorderTraversal {

	public static void main(String[] args) throws Exception {
		Integer[] nums = new Integer[] { 1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9 };

		BinaryTree tree = new BinaryTree();

		tree.construct(nums);

		List<Integer> preorder = preorderTraversal(tree.root);

		System.out.println(preorder);

	}

	public static List<Integer> preorderTraversal(TreeNode root) {
		List<Integer> list = new ArrayList<>();

		preOrder(root, list);
		return list;
	}

	private static void preOrder(TreeNode node, List<Integer> list) {
		if (node != null) {
			list.add(node.val);
			preOrder(node.left, list);
			preOrder(node.right, list);
		}		
	}

}
