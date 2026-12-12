package leetCodeQuestionsPackage;

import java.util.ArrayList;
import java.util.List;

import binaryTreeUtilityPackage.BinaryTree;
import binaryTreeUtilityPackage.TreeNode;

/**
 *
 * LeetCode Q94 - Binary Tree Inorder Traversal
 *
 * 📘 Problem:
 *
 * Given the root of a binary tree, return the inorder traversal of its nodes'
 * values.
 *
 * Inorder traversal follows:
 *
 * Left → Root → Right
 *
 * 🧩 Example:
 *
 * Input Tree:
 *
 *             1
 *              \
 *               2
 *              / \
 *             3   4
 *
 * Inorder:
 *
 * [1, 3, 2, 4]
 *
 * ⚙️ Approach:
 *
 * The solution uses recursion to perform a Depth-First Search (DFS).
 *
 * For every node:
 *
 * 1. Recursively traverse the left subtree.
 * 2. Add the current node's value to the result.
 * 3. Recursively traverse the right subtree.
 *
 * The recursive call stack automatically keeps track of the parent nodes while
 * the traversal moves deeper into the tree.
 *
 * 🧩 Recursive Flow:
 *
 * inorder(node)
 *      ↓
 * inorder(node.left)
 *      ↓
 * add node.value
 *      ↓
 * inorder(node.right)
 *
 * 🧠 Why Inorder?
 *
 * Inorder traversal is particularly important for Binary Search Trees (BSTs).
 * For a valid BST, inorder traversal produces the values in sorted order.
 *
 * 🧮 Complexity Analysis:
 *
 * Time  : O(N)
 *
 * Every node is visited exactly once.
 *
 * Space : O(H)
 *
 * H = height of the binary tree.
 *
 * The space is used by the recursive call stack. In the worst case of a
 * completely skewed tree, H can become N.
 *
 * 🔍 Related Topics:
 *
 * Binary Tree, Tree Traversal, DFS, Recursion, Inorder Traversal, Binary Search
 * Tree
 *
 * Author: Nishant Anand
 * Repository: Java Learning
 
 * Overview:
 *   Return node values using left, root, right traversal.
 *
 * Complexity:
 *   O(n) time, O(h) recursion stack and O(n) output storage.
 *
 */
public class Q94_BinaryTreeInOrderTraversal {

	/**
	 * Demonstrates the Binary Tree Inorder Traversal solution.
	 *
	 * A level-order representation is first converted into a BinaryTree, after
	 * which the root node is passed to the LeetCode-style solution method.
	 *
	 * @param args Command-line arguments
	 * @throws Exception if BinaryTree construction fails
	 */
	public static void main(String[] args) throws Exception {

		/*
		 * Level-order representation of the Binary Tree.
		 *
		 * null represents a missing child.
		 *
		 * The array is converted into an actual Binary Tree using the utility
		 * BinaryTree implementation.
		 */
		Integer[] nums = new Integer[] { 1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9 };

		BinaryTree tree = new BinaryTree();

		tree.construct(nums);

		/*
		 * Run the inorder traversal starting from the root.
		 */
		List<Integer> inorder = inorderTraversal(tree.root);

		System.out.println(inorder);
	}

	/**
	 * Returns the inorder traversal of the supplied binary tree.
	 *
	 * Inorder traversal follows:
	 *
	 * Left → Root → Right
	 *
	 * A result list is created once and passed through the recursive traversal.
	 *
	 * @param node Root node of the binary tree
	 *
	 * @return List containing node values in inorder sequence
	 */
	public static List<Integer> inorderTraversal(TreeNode node) {

		List<Integer> inOrder = new ArrayList<>();

		/*
		 * Use a helper method so that the same result list can be shared across all
		 * recursive calls instead of creating a new list at every node.
		 */
		inorder(node, inOrder);

		return inOrder;
	}

	/**
	 * Recursively performs inorder traversal and appends node values to the
	 * supplied result list.
	 *
	 * The important ordering is:
	 *
	 * 1. Left subtree 2. Current node 3. Right subtree
	 *
	 * @param node    Current node being processed
	 * @param inOrder Result list where traversed values are collected
	 */
	public static void inorder(TreeNode node, List<Integer> inOrder) {

		/*
		 * Base case:
		 *
		 * A null node represents an empty subtree, so there is nothing to traverse.
		 */
		if (node == null) {
			return;
		}

		/*
		 * First completely traverse the left subtree.
		 */
		inorder(node.left, inOrder);

		/*
		 * Once the left subtree is complete, process the current node.
		 */
		inOrder.add(node.val);

		/*
		 * Finally, traverse the right subtree.
		 */
		inorder(node.right, inOrder);
	}
}