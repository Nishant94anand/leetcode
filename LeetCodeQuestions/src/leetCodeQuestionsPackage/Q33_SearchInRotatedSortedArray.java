package leetCodeQuestionsPackage;

/**
 *
 * LeetCode Q33 - Search in Rotated Sorted Array
 *
 * 📘 Problem:
 *
 * Given an integer array nums sorted in ascending order with distinct values,
 * the array may have been rotated at an unknown pivot.
 *
 * Given a target value, return its index if the target exists in the array.
 * Otherwise, return -1.
 *
 * The solution must run in O(log N) time.
 *
 * 🧩 Example:
 *
 * Input:
 *
 * nums = [4, 5, 6, 7, 0, 1, 2]
 * target = 0
 *
 * Output:
 *
 * 4
 *
 * The original sorted array:
 *
 * [0, 1, 2, 4, 5, 6, 7]
 *
 * was rotated around the pivot:
 *
 * [4, 5, 6, 7] [0, 1, 2]
 *
 * ⚙️ Approach:
 *
 * A normal Binary Search cannot be directly applied because the complete
 * array is no longer sorted after rotation.
 *
 * However, at every point in the search, at least one of the two halves
 * around the middle element must still be sorted.
 *
 * The two possible cases are:
 *
 * 1. Left half is sorted:
 *
 *    nums[left] <= nums[mid]
 *
 * 2. Right half is sorted:
 *
 *    nums[left] > nums[mid]
 *
 * Once the sorted half is identified, we can determine whether the target
 * belongs to that half by comparing it with the sorted half's boundaries.
 *
 * 🧩 Case 1 - Left Half is Sorted:
 *
 * If:
 *
 *    nums[left] <= nums[mid]
 *
 * then:
 *
 *    nums[left ... mid]
 *
 * is sorted.
 *
 * We check whether:
 *
 *    nums[left] <= target <= nums[mid]
 *
 * If the target lies within this range, it must be in the left half.
 *
 * Therefore:
 *
 *    right = mid - 1
 *
 * Otherwise, search the right half:
 *
 *    left = mid + 1
 *
 * 🧩 Case 2 - Right Half is Sorted:
 *
 * If the left half is not sorted, the right half must be sorted:
 *
 *    nums[mid ... right]
 *
 * We check whether:
 *
 *    nums[mid] <= target <= nums[right]
 *
 * If the target lies within this range, search the right half:
 *
 *    left = mid + 1
 *
 * Otherwise, search the left half:
 *
 *    right = mid - 1
 *
 * 🧠 Important Observation:
 *
 * The key to this problem is not trying to find the rotation point first.
 *
 * Instead, every iteration:
 *
 *    1. Find mid.
 *    2. Determine which half is sorted.
 *    3. Check whether target can exist in that sorted half.
 *    4. Discard one half.
 *
 * This allows the search space to be reduced by approximately half on every
 * iteration, preserving Binary Search's O(log N) complexity.
 *
 * 🧮 Complexity Analysis:
 *
 * Time : O(log N)
 *
 * At least half of the remaining search space is discarded during every
 * iteration.
 *
 * Space : O(1)
 *
 * Only a constant number of variables are used.
 *
 * 🧠 Key Insights:
 *
 * - The array contains distinct values.
 * - At least one half around mid is always sorted.
 * - Identify the sorted half first.
 * - Check whether the target can lie inside the sorted half's range.
 * - Discard the half that cannot contain the target.
 * - No separate search for the rotation point is required.
 * - The search remains O(log N).
 *
 * ⚠️ Note:
 *
 * This approach relies on the distinct-element constraint of LeetCode Q33.
 *
 * With duplicate values, comparisons such as:
 *
 *    nums[left] <= nums[mid]
 *
 * may not be sufficient to determine which half is sorted.
 *
 * 🔍 Related Topics:
 *
 * Binary Search, Arrays, Rotated Sorted Array, Divide and Conquer
 *
 * Author: Nishant Anand
 * Repository: Leetcode
 
 * Overview:
 *   Return the index of target in a rotated increasing array, or -1 if absent.
 *
 * Complexity:
 *   O(log n) time, O(1) auxiliary space under distinct-values constraints.
 *
 */
public class Q33_SearchInRotatedSortedArray {

	/**
	 * Demonstrates searching for a target in a rotated sorted array.
	 *
	 * Different test cases are kept in comments for quick experimentation.
	 *
	 * @param args Command-line arguments
	 */
	public static void main(String[] args) {

		//		int[] nums = new int[] { 4, 5, 6, 7, 0, 1, 2 };
		//		int target = 3;

		//		int[] nums = new int[] { 5, 1, 3 };
		//		int target = 5;

		int[] nums = new int[] { 3, 1 };

		int target = 1;

		int index = search(nums, target);

		System.out.println(index);
	}

	/**
	 * Searches for a target value in a rotated sorted array.
	 *
	 * At every iteration, one of the two halves around the middle element is
	 * guaranteed to be sorted.
	 *
	 * The sorted half is identified and the target's range is checked to
	 * determine which half can be discarded.
	 *
	 * @param nums Rotated sorted array containing distinct integers
	 * @param target Value to search for
	 *
	 * @return Index of target if present; otherwise -1
	 */
	public static int search(int[] nums, int target) {

		int index = -1;

		int left = 0;
		int right = nums.length - 1;

		while (left <= right) {

			int mid = left + (right - left) / 2;

			/*
			 * Target found at the current midpoint.
			 */
			if (nums[mid] == target) {
				index = mid;
				break;
			}

			/*
			 * Check whether the left half is sorted.
			 *
			 * If nums[left] <= nums[mid], then:
			 *
			 *     nums[left ... mid]
			 *
			 * is sorted.
			 */
			if (nums[left] <= nums[mid]) {

				/*
				 * Check whether the target lies within the sorted left half.
				 *
				 * If it does, discard the right half.
				 */
				if (target >= nums[left] && target <= nums[mid]) {

					right = mid - 1;

				} else {

					/*
					 * Target cannot exist in the sorted left half, so search
					 * the right half.
					 */
					left = mid + 1;
				}

			} else {

				/*
				 * Left half is not sorted, therefore the right half must be
				 * sorted:
				 *
				 *     nums[mid ... right]
				 *
				 * Check whether the target lies within this sorted range.
				 */
				if (target >= nums[mid] && target <= nums[right]) {

					/*
					 * Target belongs to the sorted right half.
					 */
					left = mid + 1;

				} else {

					/*
					 * Target cannot exist in the sorted right half, so search
					 * the left half.
					 */
					right = mid - 1;
				}
			}
		}

		return index;
	}
}