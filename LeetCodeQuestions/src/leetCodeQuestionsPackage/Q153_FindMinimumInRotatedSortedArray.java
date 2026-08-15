package leetCodeQuestionsPackage;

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
