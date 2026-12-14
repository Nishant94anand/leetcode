package leetCodeQuestionsPackage;

/**
 * LeetCode Q209 - Minimum Size Subarray Sum
 * ----------------------------------------
 *
 * Overview:
 * Given an array of positive integers nums and a positive target,
 * find the minimum length of a non-empty contiguous subarray whose
 * sum is greater than or equal to target.
 * Return 0 when no such subarray exists.
 *
 * Example:
 * Input:
 *   target = 7
 *   nums = [2, 3, 1, 2, 4, 3]
 *
 * Output:
 *   2
 *
 * Explanation:
 *   The subarray [4, 3] meets the target with length 2.
 *   No single element reaches 7, so 2 is optimal.
 *
 * Approach:
 * Variable-Size Sliding Window (Expand Right, Shrink Left)
 *
 * 1. Keep left and right indices and a running sum.
 * 2. Expand the window by adding nums[right].
 * 3. While sum >= target, the current window is valid:
 *      - Update the minimum length.
 *      - Remove nums[left] from sum.
 *      - Advance left to search for a shorter valid window.
 * 4. Continue until right has processed the entire array.
 * 5. Return 0 if no valid window was ever found.
 *
 * Window Invariant:
 *   After the inner shrinking loop finishes, the remaining
 *   window has sum < target (or is empty).
 *   The algorithm considers every candidate window ending at
 *   each right position while it is still above the threshold.
 *
 * Important Constraint:
 *   The greedy shrinking reasoning relies on strictly positive
 *   nums[i]. With negative numbers, adding an element might
 *   reduce the sum and removing an element might increase it.
 *   Thus this implementation is NOT a general solution to the
 *   same question with arbitrary negative values.
 *   Such an expanded problem needs a different technique.
 *
 * Complexity:
 * Time Complexity: O(N)
 *   Each pointer advances at most N times. Although the while
 *   loop is nested, total shrinking operations are O(N).
 *
 * Space Complexity: O(1)
 *   Only pointers, a running sum, and the best length are stored.
 *
 * Edge Cases:
 *   target=4, nums=[1,4,4] -> 1
 *   target=11, nums=[1,1,1,1,1,1,1,1] -> 0
 *   target=7, nums=[2,3,1,2,4,3] -> 2
 *
 * Related Topics:
 *   Sliding Window, Two Pointers, Positive-Sum Monotonicity
 */

public class Q209_MinimumSizeSubarraySum {

	public static void main(String[] args) {
		int target = 7;
		int[] nums = new int[]{2, 3, 1, 2, 4, 3};
		
//		int target = 4;
//		int[] nums = new int[]{1, 4, 4};
		
//		int target = 11;
//		int[] nums = new int[]{1, 1, 1, 1, 1, 1, 1, 1};
		
		System.out.println(minSubArrayLen(target, nums));

	}

	public static int minSubArrayLen(int target, int[] nums) {
		int left = 0, right = 0;
		int sum = 0;
		int minLength = Integer.MAX_VALUE;
		
		while (right < nums.length) {
			int num = nums[right];
			
			sum += num;
			
			while (sum >= target && left <= right) {
				minLength = Math.min(minLength, right - left + 1);
				sum -= nums[left];
				left++;
			}
			
			right++;
		}
		
		if (minLength == Integer.MAX_VALUE) {
			minLength = 0;
		}
		
		return minLength;
	}
}