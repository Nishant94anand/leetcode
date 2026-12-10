package leetCodeQuestionsPackage;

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
		int left = 0, right = left + k - 1;
		right = 0;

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