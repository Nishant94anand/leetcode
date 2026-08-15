package leetCodeQuestionsPackage;

import java.util.ArrayList;
import java.util.List;

import binaryTreeUtilityPackage.BinaryTree;
import binaryTreeUtilityPackage.TreeNode;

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
