package leetCodeQuestionsPackage;

/**
 * LeetCode Q643 - Maximum Average Subarray I
 * ----------------------------------------
 *
 * Overview:
 *   Find the maximum average of any contiguous window of exactly k elements.
 *
 * Example:
 *   nums=[1,12,-5,-6,50,3], k=4 -> 12.75.
 *
 * Approach:
 *   Maintain a fixed-size running sum, updating the maximum at each length-k window, then divide by k.
 *
 * Complexity:
 *   O(n) time and O(1) auxiliary space; the code uses int sums under official numeric constraints.
 *
 */

public class Q643_MaximumAverageSubarrayI {

	public static void main(String[] args) {
//		int[] nums = new int[] { 1, 12, -5, -6, 50, 3 };
//		int k = 4;

		int[] nums = new int[] { 5 };
		int k = 1;

		double maxAvg = findMaxAverage(nums, k);
		System.out.println("Max Avg: " + maxAvg);

	}

	public static double findMaxAverage(int[] nums, int k) {
		// Just confirmation - not required as per question's constraints.
		double maxAvg = 0;

		if (nums.length < 1) {
			return maxAvg;
		}

		// Guaranteed that 1 <= k <= n <= 10^5
		int left = 0, right = 0;

		int maxSum = Integer.MIN_VALUE;
		int sum = 0;

		while (right < nums.length) {
			sum += nums[right];
			if (right - left + 1 == k) {
				maxSum = Math.max(maxSum, sum);
				sum -= nums[left++];
			}
			right++;
		}

		return (double) maxSum / (double) k;

	}
}