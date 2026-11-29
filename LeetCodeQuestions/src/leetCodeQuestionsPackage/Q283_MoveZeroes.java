package leetCodeQuestionsPackage;

public class Q283_MoveZeroes {

	public static void main(String[] args) {
		int[] nums = new int[]{0, 1, 0, 3, 12};
//		int[] nums = new int[]{1, 0};
		
		moveZeroes(nums);
		
		for (int num : nums) {
			System.out.println(num);
		}

	}

	// With 2 while loops - first move all nonzero elements, then make all remaining ones zero.
	/*public static void moveZeroes(int[] nums) {
		// Short circuit to optimize execution for empty and singleton arrays
		if (nums.length < 2) {
			return;
		}
		
		int read = 0, write = 0;
		
		while (read < nums.length) {
			if (nums[read] != 0) {
				nums[write++] = nums[read];
			}
			read++;
		}
		
		while (write < nums.length) {
			nums[write++] = 0;
		}
	}*/
	
	// Interchange elements - single pass.
	public static void moveZeroes(int[] nums) {
		// Short circuit to optimize execution for empty and singleton arrays
		if (nums.length < 2) {
			return;
		}
		
		int read = 0, write = 0;
		
		while (read < nums.length) {
			if (nums[read] != 0) {
				nums[write] = nums[read];
				
				if (read != write) {					
					nums[read] = 0;
				}
				write++;
			}
			read++;
		}
	}

}
