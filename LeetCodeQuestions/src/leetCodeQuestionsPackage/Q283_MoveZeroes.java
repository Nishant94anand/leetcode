package leetCodeQuestionsPackage;

/**
 * LeetCode Q283 - Move Zeroes
 * ----------------------------------------
 *
 * Overview:
 * Given an integer array nums, move all zeroes to its end
 * while preserving the relative order of non-zero elements.
 * Modify nums in-place without allocating another array.
 *
 * Example:
 * Input:
 *   nums = [0, 1, 0, 3, 12]
 *
 * Output:
 *   nums = [1, 3, 12, 0, 0]
 *
 * Explanation:
 *   Non-zero elements retain their order: 1, 3, 12.
 *   Both zeroes appear at the end.
 *
 * Approach:
 * Two Pointers - Single Pass
 *
 * 1. Return immediately for an empty or singleton array.
 * 2. Use two indices:
 *      read  - scans each array element.
 *      write - next position for a non-zero element.
 * 3. Whenever nums[read] is not zero:
 *      - Copy it to nums[write].
 *      - If read != write, clear nums[read] by setting it to 0.
 *      - Increment write.
 * 4. Advance read on every iteration. This preserves the
 *    original order of non-zero elements and leaves zeroes
 *    behind in the positions vacated by moved elements.
 *
 * Dry Run:
 *   Input: [0, 1, 0, 3, 12]
 *
 *   read   write   Action                 Array after action
 *     0      0     Zero: skip             [0, 1, 0, 3, 12]
 *     1      0     Move 1, clear index 1  [1, 0, 0, 3, 12]
 *     2      1     Zero: skip             [1, 0, 0, 3, 12]
 *     3      1     Move 3, clear index 3  [1, 3, 0, 0, 12]
 *     4      2     Move 12, clear index 4 [1, 3, 12, 0, 0]
 *
 * Alternative:
 * A commented two-pass solution is also included below:
 * first compact non-zero values, then fill the remaining
 * elements with zeroes. Both approaches have the same
 * asymptotic time and auxiliary-space complexity.
 *
 * Complexity:
 * Let N = nums.length.
 *
 * Time Complexity: O(N)
 *   - The read pointer traverses the array once.
 *   - Each iteration performs constant-time operations.
 *
 * Space Complexity: O(1)
 *   - Only two integer pointers are maintained.
 *   - The original array is modified in-place.
 *
 * Important:
 *   - The relative ordering of non-zero elements is stable.
 *   - All-zero, no-zero and empty inputs are handled.
 *   - No additional array is created.
 */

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
