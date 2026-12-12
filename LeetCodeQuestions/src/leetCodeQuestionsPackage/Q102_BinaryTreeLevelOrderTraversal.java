package leetCodeQuestionsPackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

import binaryTreeUtilityPackage.BinaryTree;
import binaryTreeUtilityPackage.TreeNode;

/**
 *
 * LeetCode Q102 - Binary Tree Level Order Traversal
 *
 * 📘 Problem:
 *
 * Given the root of a binary tree, return the level order traversal of its
 * nodes' values.
 *
 * Level order traversal visits the tree from top to bottom, processing all
 * nodes belonging to the same level from left to right.
 *
 * 🧩 Example:
 *
 * Input Tree:
 *
 *              3
 *            /   \
 *           9     20
 *                /  \
 *               15   7
 *
 * Level Order:
 *
 * [[3], [9, 20], [15, 7]]
 *
 * ⚙️ Approach:
 *
 * Use a Queue to perform Breadth-First Search (BFS).
 *
 * The important part of this implementation is using q.size() to identify the
 * number of nodes belonging to the current level.
 *
 * Before processing a level:
 *
 *     int levelSize = q.size();
 *
 * The next level's nodes may be added to the Queue while processing the current
 * level, but only levelSize nodes are processed in the current iteration.
 *
 * This effectively creates a boundary between consecutive levels without
 * requiring a special marker or null node.
 *
 * 🧩 Level Processing:
 *
 * Initially:
 *
 * Queue = [3]
 *
 * levelSize = 1
 *
 * Process 1 node:
 *
 * [3]
 *
 * Add its children:
 *
 * Queue = [9, 20]
 *
 * Next iteration:
 *
 * levelSize = 2
 *
 * Process exactly 2 nodes:
 *
 * [9, 20]
 *
 * Add their children:
 *
 * Queue = [15, 7]
 *
 * Next iteration:
 *
 * levelSize = 2
 *
 * Process:
 *
 * [15, 7]
 *
 * Final result:
 *
 * [[3], [9, 20], [15, 7]]
 *
 * 🧠 Why Capture q.size() Before the Loop?
 *
 * The Queue contains both the nodes of the current level and, as we process
 * them, the nodes belonging to the next level.
 *
 * Therefore, we must capture the current Queue size before adding children.
 *
 * Example:
 *
 * Queue before processing Level 2:
 *
 * [9, 20]
 *
 * levelSize = 2
 *
 * Even after processing 9 and adding its children, the loop still processes
 * only the original 2 nodes belonging to Level 2.
 *
 * This is what allows the algorithm to construct one List<Integer> per level.
 *
 * 🧮 Complexity Analysis:
 *
 * Time : O(N)
 *
 * Every node is added to and removed from the Queue exactly once.
 *
 * Space : O(N)
 *
 * The Queue can contain O(N) nodes in the worst case, and the returned result
 * itself also contains all N node values.
 *
 * Auxiliary Space : O(W)
 *
 * W = maximum width of the Binary Tree.
 *
 * The Queue stores nodes belonging to the current and upcoming levels.
 *
 * 🧠 Key Insights:
 *
 * - Queue provides the Breadth-First Search traversal.
 * - q.size() provides the boundary of the current level.
 * - The current level size must be captured before processing its nodes.
 * - Children are added to the Queue for the next level.
 * - No sentinel/null marker is required.
 * - A separate List<Integer> is created for every tree level.
 *
 * 🔍 Related Topics:
 *
 * Binary Trees, BFS, Queue, Level Order Traversal, Breadth-First Search
 *
 * Author: Nishant Anand
 * Repository: Java Learning
 
 * Overview:
 *   Return tree node values grouped by depth from top to bottom.
 *
 * Complexity:
 *   O(n) time; O(w) queue space plus O(n) output, where w is maximum width.
 *
 */
public class Q102_BinaryTreeLevelOrderTraversal {

	/**
	 * Demonstrates Binary Tree Level Order Traversal.
	 *
	 * The input is first converted into a Binary Tree using the utility class and
	 * then passed to the LeetCode-style levelOrder method.
	 *
	 * @param args Command-line arguments
	 *
	 * @throws Exception if Binary Tree construction fails
	 */
	public static void main(String[] args) throws Exception {

		/*
		 * Level-order representation of the Binary Tree.
		 *
		 * The resulting tree is:
		 *
		 *              3
		 *            /   \
		 *           9     20
		 *                /  \
		 *               15   7
		 *
		 * Expected Level Order:
		 *
		 * [[3], [9, 20], [15, 7]]
		 */
		Integer[] nums = new Integer[] { 3, 9, 20, null, null, 15, 7 };

		BinaryTree tree = new BinaryTree();

		/*
		 * Construct the Binary Tree from its level-order representation.
		 */
		tree.construct(nums);

		/*
		 * Perform level order traversal starting from the root.
		 */
		List<List<Integer>> levelOrder = levelOrder(tree.root);

		System.out.println(levelOrder);
	}

	/**
	 * Returns the level order traversal of the supplied Binary Tree.
	 *
	 * Breadth-First Search is performed using a Queue. At the beginning of every
	 * iteration, q.size() is captured to determine exactly how many nodes belong
	 * to the current level.
	 *
	 * @param root Root node of the Binary Tree
	 *
	 * @return List of levels, where every inner list contains the values of one
	 *         tree level from left to right
	 */
	public static List<List<Integer>> levelOrder(TreeNode root) {

		List<List<Integer>> list = new ArrayList<>();

		/*
		 * An empty tree has no levels, so return an empty result.
		 */
		if (root == null) {
			return list;
		}

		/*
		 * Queue is used for Breadth-First Search.
		 *
		 * Nodes are processed from left to right because the left child is added
		 * before the right child.
		 */
		Queue<TreeNode> q = new ArrayDeque<>();

		q.offer(root);

		while (!q.isEmpty()) {

			/*
			 * Capture the number of nodes currently present in the Queue.
			 *
			 * These nodes belong to exactly one level.
			 *
			 * Children added during this iteration belong to the next level and
			 * will be processed in the next iteration.
			 */
			int levelSize = q.size();

			List<Integer> levelValues = new ArrayList<>();

			/*
			 * Process only the nodes that belonged to the current level when
			 * this iteration started.
			 */
			for (int i = 0; i < levelSize; ++i) {

				TreeNode node = q.poll();

				/*
				 * Add children to the Queue for the next level.
				 *
				 * Left child is added first so that the next level is processed
				 * from left to right.
				 */
				if (node.left != null) {
					q.offer(node.left);
				}

				if (node.right != null) {
					q.offer(node.right);
				}

				/*
				 * Add the current node's value to the list representing this
				 * level.
				 */
				levelValues.add(node.val);
			}

			/*
			 * The current level is completely processed, so add its values to
			 * the final result.
			 */
			list.add(levelValues);
		}

		return list;
	}
}