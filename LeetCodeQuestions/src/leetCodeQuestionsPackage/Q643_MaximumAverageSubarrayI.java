package leetCodeQuestionsPackage;

public class Q643_MaximumAverageSubarrayI {

	public static void main(String[] args) {
		int[] nums = new int[] { 1, 12, -5, -6, 50, 3 };
		int k = 4;

		//		int[] nums = new int[]{5};
		//		int k = 1;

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

		int maxSum = populateSum(nums, left, right);
		int sum = maxSum;

		while (right < nums.length - 1) {
			sum = sum - nums[left++] + nums[++right];
			maxSum = Math.max(maxSum, sum);
		}

		return (double) maxSum / (double) k;

	}

	private static int populateSum(int[] nums, int left, int right) {
		int sum = 0;

		for (int i = left; i <= right; ++i) {
			sum += nums[i];
		}

		return sum;
	}

}