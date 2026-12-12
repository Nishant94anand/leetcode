package leetCodeQuestionsPackage;

/**
 *
 * LeetCode Q704 - Binary Search
 *
 * 📘 Problem Statement:
 *
 * Given an array of integers nums which is sorted in ascending order,
 * and an integer target, write a function to search target in nums.
 *
 * If target exists, return its index.
 *
 * If target does not exist, return -1.
 *
 * The solution must have O(log N) runtime complexity.
 *
 * 🧩 Example 1:
 *
 * Input:
 *
 * nums = [-1,0,3,5,9,12]
 * target = 9
 *
 * Output:
 *
 * 4
 *
 * Explanation:
 *
 * nums[4] = 9, so the target is found at index 4.
 *
 * 🧩 Example 2:
 *
 * Input:
 *
 * nums = [-1,0,3,5,9,12]
 * target = 2
 *
 * Output:
 *
 * -1
 *
 * Explanation:
 *
 * The target does not exist in the array.
 *
 * ⚙️ Approach:
 *
 * Binary Search works because the input array is sorted.
 *
 * Maintain a search range using two pointers:
 *
 * start -> Beginning of current search range
 * end   -> End of current search range
 *
 * At every iteration:
 *
 * 1. Calculate the middle index.
 *
 * 2. If nums[pivot] == target:
 *       Target found.
 *
 * 3. If nums[pivot] > target:
 *       Target can only exist on the left side.
 *       Move end to pivot - 1.
 *
 * 4. If nums[pivot] < target:
 *       Target can only exist on the right side.
 *       Move start to pivot + 1.
 *
 * Each iteration eliminates approximately half of the remaining search space.
 *
 * 🧩 Dry Run:
 *
 * Input:
 *
 * nums = [-1,0,3,5,9,12]
 * target = 9
 *
 * Initial:
 *
 * start = 0
 * end   = 5
 *
 * pivot = 2
 *
 * nums[2] = 3
 *
 * 3 < 9
 *
 * Therefore target must be on the right.
 *
 * start = 3
 *
 * -----------------------------------
 *
 * start = 3
 * end   = 5
 *
 * pivot = 4
 *
 * nums[4] = 9
 *
 * 9 == 9
 *
 * Target found at index 4.
 *
 * 🧮 Complexity Analysis:
 *
 * Time  : O(log N)
 *
 * The search space is divided approximately in half after every iteration.
 *
 * Space : O(1)
 *
 * Only a few variables are used regardless of input size.
 *
 * 🧠 Key Insights:
 *
 * - Binary Search requires the input to be sorted.
 * - The search range is represented by [start, end].
 * - Every comparison eliminates roughly half of the remaining elements.
 * - If nums[pivot] is greater than target, search the left half.
 * - If nums[pivot] is smaller than target, search the right half.
 * - The loop condition start <= end ensures the final single-element range
 *   is also checked.
 *
 * 🔍 Related Topics:
 *
 * Arrays, Binary Search, Divide and Conquer, Searching Algorithms
 *
 * Author: Nishant Anand
 * Repository: DSA Learning
 
 * Overview:
 *   Return target index in ascending sorted array, otherwise -1.
 *
 * Example:
 *   nums=[-1,0,3,5,9,12], target=9 -> 4.
 *
 * Complexity:
 *   O(log n) time and O(1) auxiliary space for iterative binary search.
 *
 */
public class Q704_BinarySearch {

	/**
	 * Demonstrates Binary Search.
	 *
	 * @param args Command-line arguments
	 */
	public static void main(String[] args) {

//		int[] nums = new int[] { -1, 0, 3, 5, 9, 12 };
//		int target = 2;

		int[] nums = new int[] { 5 };

		int target = 5;

		int index = search(nums, target);

		System.out.println(index);
	}

	/**
	 * Searches for a target value in a sorted array using Binary Search.
	 *
	 * The search range is repeatedly divided into two halves until the target
	 * is found or the search range becomes empty.
	 *
	 * @param nums Sorted array of integers
	 * @param target Value to search for
	 *
	 * @return Index of target if found, otherwise -1
	 */
	public static int search(int[] nums, int target) {

		/*
		 * Quick rejection:
		 *
		 * 1. Empty array contains no target.
		 * 2. If the smallest value is greater than target, target cannot exist.
		 * 3. If the largest value is smaller than target, target cannot exist.
		 */
		if (nums.length == 0
				|| nums[0] > target
				|| nums[nums.length - 1] < target) {

			return -1;
		}

		int start = 0;

		int end = nums.length - 1;

		/*
		 * Continue while there is at least one candidate index remaining.
		 *
		 * start == end represents a search range containing exactly one element,
		 * which still needs to be checked.
		 */
		while (start <= end) {

			System.out.println(
					"Start: " + start + " | End: " + end);

			/*
			 * Calculate the middle index.
			 *
			 * Using this form avoids potential integer overflow that could occur
			 * with (start + end) / 2 for very large indices.
			 */
			int pivot =
					start + (end - start) / 2;

			if (nums[pivot] == target) {

				/*
				 * Target found.
				 */
				return pivot;

			} else if (nums[pivot] > target) {

				/*
				 * nums[pivot] is greater than target.
				 *
				 * Since the array is sorted, everything to the right of pivot
				 * is also greater than target.
				 *
				 * Therefore discard the right half.
				 */
				end = pivot - 1;

			} else {

				/*
				 * nums[pivot] is smaller than target.
				 *
				 * Since the array is sorted, everything to the left of pivot
				 * is also smaller than target.
				 *
				 * Therefore discard the left half.
				 */
				start = pivot + 1;
			}
		}

		/*
		 * Search range became empty.
		 *
		 * Target does not exist in the array.
		 */
		return -1;
	}
}