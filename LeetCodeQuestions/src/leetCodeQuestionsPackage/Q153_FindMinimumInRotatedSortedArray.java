package leetCodeQuestionsPackage;

/**
 * LeetCode Q153 - Find Minimum in Rotated Sorted Array
 * ----------------------------------------
 *
 * Overview:
 *   Find the minimum value in a rotated sorted array (distinct elements in the official problem).
 *
 * Example:
 *   nums=[3,4,5,1,2] -> 1.
 *
 * Approach:
 *   Use binary search and compare mid against a boundary to retain the half containing the pivot; two variants are present.
 *
 * Complexity:
 *   O(log n) time, O(1) space for the distinct-element binary-search invariant.
 *
 */

public class Q153_FindMinimumInRotatedSortedArray {

	public static void main(String[] args) {
		int[] nums = new int[] {2,2,2,2};
		int min = findMin(nums);
		
		System.out.println(findMin(nums));
		System.out.println(findMin_Optimized(nums));

	}

	public static int findMin(int[] nums) {		
		int left = 0;
		int len = nums.length;
		int right = len - 1;
		int min = 0;
		
		while (left <= right) {
			if (left == right) {
				min = nums[left];
				break;
			}
			
			if (right - left == 1) {
				min = Math.min(nums[left], nums[right]);
				break;
			}
			
			// Atleast 3 elements
			if (nums[left] <= nums[right]) {
				min = nums[left];
				break;
			}
			
			int mid = (left + right)/2;
			
			if (nums[left] >= nums[mid]) {
				right = mid;
			} else {
				left = mid;
			}		
			
			
		}
		
		return min;

	}
	
	public static int findMin_Optimized(int[] nums) {
	    int left = 0, right = nums.length - 1;
	    
	    while (left < right) {              // note: < not <=
	        int mid = left + (right - left) / 2;
	        
	        if (nums[mid] > nums[right]) {
	            left = mid + 1;            // min right half mein (mid nahi ho sakta)
	        } else {
	            right = mid;               // min left half mein (mid ho sakta hai)
	        }
	    }
	    return nums[left];                 // left == right pe converge
	}

}
