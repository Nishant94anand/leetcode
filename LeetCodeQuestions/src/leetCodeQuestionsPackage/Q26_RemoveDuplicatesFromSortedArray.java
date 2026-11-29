
package leetCodeQuestionsPackage;

/**
 * LeetCode Q26 - Remove Duplicates from Sorted Array
 * ----------------------------------------
 *
 * Overview:
 * Given an integer array nums sorted in non-decreasing order,
 * remove duplicates in-place so that each unique element
 * appears exactly once.
 *
 * Return the number of unique elements (k).
 *
 * The first k positions of nums must contain all unique
 * elements in their original sorted order.
 *
 * Elements beyond index k - 1 are irrelevant.
 *
 * Example:
 * Input:
 *   nums = [1, 1, 3, 4]
 *
 * Output:
 *   k = 3
 *   nums = [1, 3, 4, _]
 *
 * Explanation:
 *   The unique elements are [1, 3, 4].
 *   Only the first k elements are considered valid.
 *
 * Approach:
 * Two Pointers - Read and Write
 *
 * 1. Since the array is sorted, duplicate values occur
 *    consecutively.
 *
 * 2. If the array contains fewer than two elements,
 *    return its length because no duplicates are possible.
 *
 * 3. Initialize two pointers:
 *    - read  = Scans every element in the array.
 *    - write = Points to the last unique element stored.
 *
 * 4. Traverse the array using the read pointer.
 *
 *    - If nums[read] == nums[write], the current element
 *      is a duplicate and can be skipped.
 *
 *    - Otherwise, a new distinct element is found:
 *        a. Increment write.
 *        b. Copy nums[read] into nums[write].
 *
 * 5. After traversal, indices [0, write] contain
 *    all unique elements in sorted order.
 *
 * 6. Return write + 1 as the number of unique elements.
 *
 * Example Dry Run:
 *
 *   nums = [1, 1, 3, 4]
 *
 *   read  write   Action
 *   ------------------------------------------
 *     0     0     Same element, skip
 *     1     0     Duplicate 1, skip
 *     2     1     New value 3, write at index 1
 *     3     2     New value 4, write at index 2
 *
 *   Final first k elements = [1, 3, 4]
 *   Return k = 3.
 *
 * Complexity:
 * Let N = Number of elements in nums.
 *
 * Time Complexity: O(N)
 *   - The read pointer traverses the array once.
 *   - Each comparison and assignment takes O(1).
 *
 * Space Complexity: O(1)
 *   - Only two integer pointers are maintained.
 *   - Duplicates are removed in-place without
 *     allocating an additional array.
 *
 * Important:
 *   - The input array must already be sorted.
 *   - The algorithm preserves the relative order
 *     of all unique elements.
 *   - The original array is modified in-place.
 *   - Only the first k positions are relevant.
 */

public class Q26_RemoveDuplicatesFromSortedArray {

	public static void main(String[] args) {

		int[] nums = new int[] { 1, 1, 3, 4 };

		int k = removeDuplicates(nums);

		for (int i = 0; i < k; ++i) {
			System.out.println(nums[i]);
		}
	}

	public static int removeDuplicates(int[] nums) {

		// Duplicate is possible only if at least 2 elements are present
		if (nums.length < 2) {
			return nums.length;
		}

		int read = 0, write = 0;

		while (read < nums.length) {

			if (nums[read] != nums[write]) {
				nums[++write] = nums[read];
			}

			read++;
		}

		return write + 1;
	}
}
