package binaryTreeUtilityPackage;

import java.util.ArrayDeque;
import java.util.Queue;

public class BinaryTree {
	public int size;
	public TreeNode root;
	
	public void construct(Integer[] values) throws Exception {

		/*
		 * A null root is not treated as a deletion operation.
		 *
		 * The tree must be explicitly managed rather than using construct() to
		 * delete/reset the tree.
		 */
		if (values.length == 0 || values[0] == null) {
			throw new Exception("Don't use this method to delete the nodes.");
		}

		/*
		 * Reset the existing tree before constructing a new one.
		 */
		root = new TreeNode(values[0]);
		size = 0;

		/*
		 * Only actual nodes are stored in the Queue.
		 *
		 * This avoids creating dummy nodes for null child positions.
		 */
		Queue<TreeNode> queue = new ArrayDeque<>();
		queue.add(root);

		size++;

		/*
		 * Number of consecutive child positions skipped because the corresponding
		 * input values were null.
		 */
		int skipParentCount = 0;

		for (int i = 1; i < values.length; ++i) {

			if (queue.isEmpty()) {
				throw new Exception("Queue Empty, Invalid input");
			}

			Integer value = values[i];

			/*
			 * A null value means that this child position is intentionally absent.
			 *
			 * No BinaryTreeNode is created. Instead, remember that one child
			 * position has been skipped.
			 */
			if (value == null) {
				skipParentCount++;
				continue;
			}

			size++;

			TreeNode node =
					new TreeNode(values[i]);

			/*
			 * Attach the next real node after accounting for any null positions
			 * encountered since the previous real node.
			 */
			assignToParent(queue, skipParentCount, node);

			/*
			 * The skipped positions have now been consumed.
			 */
			skipParentCount = 0;
		}
	}
	
	/**
	 * Assigns a newly created node to the appropriate parent while respecting
	 * null child positions encountered in the level-order input.
	 *
	 * skipParentCount represents child positions that were explicitly skipped
	 * because their input values were null.
	 *
	 * The Queue contains only actual nodes, so null positions are represented
	 * through skipParentCount rather than dummy node objects.
	 *
	 * @param queue Queue containing nodes with pending child positions
	 * @param skipParentCount Number of skipped null child positions
	 * @param node Newly created node to attach
	 *
	 * @throws Exception if the Queue becomes empty before the node can be
	 *         assigned
	 */
	private void assignToParent(Queue<TreeNode> queue, int skipParentCount, TreeNode node)
			throws Exception {

		/*
		 * More than one skipped position means one or more parents may have
		 * already consumed both child positions.
		 *
		 * Such parents can be removed from the Queue.
		 */
		while (skipParentCount > 1) {

			if (queue.isEmpty()) {
				throw new Exception(
						"Queue Empty, Invalid input");
			}

			/*
			 * For skipParentCount > 1, the current parent is guaranteed to
			 * be completely passed over.
			 */
			TreeNode topNode = queue.poll();

			/*
			 * If the left child is absent, both child positions are skipped.
			 *
			 * Otherwise only the right child position can be skipped.
			 */
			if (topNode.left == null) {

				skipParentCount -= 2;

			} else {

				skipParentCount--;
			}
		}

		if (queue.isEmpty()) {
			throw new Exception("Queue Empty, Invalid input");
		}

		/*
		 * Exactly one child position was skipped before the new node.
		 */
		if (skipParentCount == 1) {

			TreeNode topNode = queue.peek();

			if (topNode.left == null) {

				/*
				 * Left position was the skipped position.
				 *
				 * Therefore the new node belongs to the right child.
				 */
				topNode.right = node;

				/*
				 * Both child positions of this parent are now consumed.
				 */
				queue.poll();

			} else {

				/*
				 * Left child already exists, so the skipped position represents
				 * this parent's right child.
				 *
				 * The parent is now complete and is removed.
				 */
				queue.poll();

				/*
				 * The new node belongs to the next available parent.
				 */
				topNode = queue.peek();

				topNode.left = node;
			}

		} else {

			/*
			 * skipParentCount == 0
			 *
			 * No child positions were skipped, so simply use the first available
			 * child position of the current parent.
			 */
			TreeNode topNode = queue.peek();

			if (topNode.left == null) {

				topNode.left = node;

			} else {

				topNode.right = node;

				/*
				 * Both child positions are now assigned.
				 */
				queue.poll();
			}
		}

		/*
		 * The newly inserted node can itself become a future parent.
		 */
		queue.add(node);
	}

}
