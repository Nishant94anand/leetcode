package leetCodeQuestionsPackage;

import java.util.ArrayList;
import java.util.List;

import binaryTreeUtilityPackage.BinaryTree;
import binaryTreeUtilityPackage.TreeNode;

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
