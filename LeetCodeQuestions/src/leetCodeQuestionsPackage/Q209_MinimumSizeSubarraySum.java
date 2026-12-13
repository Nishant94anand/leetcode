package leetCodeQuestionsPackage;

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