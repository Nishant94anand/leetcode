
package leetCodeQuestionsPackage;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode Q2461 - Maximum Sum of Distinct Subarrays With Length K
 * ----------------------------------------
 *
 * Overview:
 * Given an integer array nums and an integer k, find the
 * maximum sum of a contiguous subarray of length exactly k
 * containing only distinct elements.
 *
 * A subarray is valid if:
 *   1. It contains exactly k elements.
 *   2. Every element in the subarray is unique.
 *
 * Return the maximum sum among all valid subarrays.
 * If no valid subarray exists, return 0.
 *
 * Extended Constraint:
 *   Unlike the original LeetCode problem, this implementation
 *   also supports negative integers in nums.
 *
 *   Therefore, the maximum sum is initialized to
 *   Long.MIN_VALUE instead of 0, ensuring that a valid
 *   negative-sum window is not incorrectly ignored.
 *
 * Example 1:
 * Input:
 *   nums = [1, 5, 4, 2, 9, 9, 9]
 *   k = 3
 *
 * Output:
 *   15
 *
 * Explanation:
 *   Valid windows:
 *     [1, 5, 4] -> Sum = 10
 *     [5, 4, 2] -> Sum = 11
 *     [4, 2, 9] -> Sum = 15
 *
 *   Remaining windows contain duplicate 9s.
 *   Maximum valid sum = 15.
 *
 * Example 2 (Negative Numbers):
 * Input:
 *   nums = [-5, -2]
 *   k = 2
 *
 * Output:
 *   -7
 *
 * Explanation:
 *   Both elements are distinct, so [-5, -2] is a valid
 *   window with sum -7.
 *
 *   Initializing maxSum to 0 would give an incorrect result.
 *
 * Example 3 (No Valid Window):
 * Input:
 *   nums = [4, 4, 4]
 *   k = 3
 *
 * Output:
 *   0
 *
 * Explanation:
 *   No subarray of length 3 contains distinct elements.
 *
 * Approach:
 * Sliding Window + HashSet + Two Pointers
 *
 * 1. Maintain two pointers:
 *      left  = Beginning of the current window.
 *      right = Index of the next element to process.
 *
 * 2. Maintain a HashSet<Integer> named window to store
 *    the distinct elements currently inside the window.
 *
 * 3. Maintain:
 *      sum    = Sum of elements in the current window.
 *      maxSum = Maximum sum found among valid windows.
 *
 * 4. For every nums[right]:
 *
 *    Case A: The element already exists in the HashSet.
 *
 *      - Remove nums[left] from the HashSet.
 *      - Subtract nums[left] from sum.
 *      - Increment left.
 *      - Do not increment right.
 *
 *      This repeats until the duplicate element is removed.
 *
 *    Case B: The element does not exist in the HashSet.
 *
 *      - Add nums[right] to the HashSet.
 *      - Add nums[right] to sum.
 *
 *      - If the window size becomes greater than k:
 *          Remove the leftmost element.
 *          Subtract its value from sum.
 *          Increment left.
 *
 *      - If the window size becomes exactly k:
 *          Update maxSum.
 *
 *      - Increment right.
 *
 * 5. Since duplicates are removed before inserting a new
 *    element, the HashSet always contains distinct values.
 *
 * 6. If no valid window was encountered, maxSum remains
 *    Long.MIN_VALUE. Return 0 in that case.
 *
 * Sliding Window Invariant:
 *
 *   - The window contains only distinct elements.
 *   - The window size never exceeds k after an iteration.
 *   - The variable sum represents the sum of all elements
 *     currently stored in the window.
 *   - The right pointer never moves backward.
 *   - The left pointer only moves forward.
 *
 * Complexity:
 * Let:
 *   N = Number of elements in nums.
 *   K = Required subarray length.
 *
 * Time Complexity: O(N) expected
 *   - The right pointer advances at most N times.
 *   - The left pointer also advances at most N times.
 *   - HashSet add(), remove(), and contains() take
 *     O(1) time on average.
 *   - Total pointer movement is at most O(2N).
 *
 * Space Complexity: O(K)
 *   - The HashSet stores at most K distinct elements.
 *   - Other variables require O(1) additional space.
 *
 * Important:
 *   - Sliding Window is useful because the boundaries
 *     move monotonically forward.
 *   - The algorithm does not require nums to be sorted.
 *   - Using long prevents overflow of the running sum
 *     for large integer values.
 *   - Negative numbers are supported.
 *   - If no valid length-K window exists, return 0.
 *
 * Assumption:
 *   k is positive, as required by the problem constraints.
 
 * Example:
 *   nums=[-5,-2], k=2 -> -7 (extended negative-input case).
 *
 */

public class Q2461_MaximumSumOfDistinctSubarraysWithLengthK {

	public static void main(String[] args) {

		// int[] nums = new int[] { 1, 5, 4, 2, 9, 9, 9 };
		// int k = 3;

		// int[] nums = new int[] { 4, 4, 4 };
		// int k = 3;

		// int[] nums = new int[] { 9, 5, 9, 2, 9, 9 };
		// int k = 3;

		int[] nums = new int[] { -5, -2 };
		int k = 2;

		long response = maximumSubarraySum(nums, k);

		System.out.println(response);
	}

	// Allowing for negatives too
	public static long maximumSubarraySum(int[] nums, int k) {

		long sum = 0L;
		long maxSum = Long.MIN_VALUE;

		int len = nums.length;

		if (k > len) {
			return sum;
		}

		int left = 0, right = 0;

		Set<Integer> window = new HashSet<>();

		while (right < len) {

			int num = nums[right];
			int leftNum = nums[left];

			if (window.contains(num)) {

				sum -= leftNum;
				window.remove(leftNum);
				left++;

			} else {

				sum += num;
				window.add(num);

				if (window.size() > k) {

					sum -= leftNum;
					window.remove(leftNum);
					left++;
				}

				if (window.size() == k) {
					maxSum = Math.max(maxSum, sum);
				}

				right++;
			}
		}

		if (maxSum == Long.MIN_VALUE) {
			maxSum = 0;
		}

		return maxSum;
	}
}