package leetCodeQuestionsPackage;

/**
 * LeetCode Q167 - Two Sum II: Input Array Is Sorted
 * -------------------------------------------------
 * 📘 Overview:
 * Given a 1-indexed array of integers sorted in non-decreasing order,
 * find two numbers such that they add up to a specific target number.
 *
 * Return the indices of the two numbers (1-based indexing).
 *
 * It is guaranteed that exactly one solution exists.
 *
 * 🧩 Examples:
 * Input  : numbers = [2,7,11,15], target = 9
 * Output : [1,2]
 *
 * Input  : numbers = [2,3,4], target = 6
 * Output : [1,3]
 *
 * Input  : numbers = [-1,0], target = -1
 * Output : [1,2]
 *
 * ⚙️ Approach:
 * Since the array is already sorted:
 *
 * 1. Initialize two pointers:
 *    - left  -> beginning of array
 *    - right -> end of array
 *
 * 2. Calculate the sum of values at both pointers.
 *
 * 3. Based on the sum:
 *    - If sum > target:
 *      Move right pointer leftwards.
 *
 *    - If sum < target:
 *      Move left pointer rightwards.
 *
 *    - If sum == target:
 *      Return the required 1-based indices.
 *
 * 4. Continue until pointers meet.
 *
 * 🧮 Complexity Analysis:
 * Time  : O(n)
 * Space : O(1)
 *
 * 🧠 Key Insights:
 * - The array is sorted, allowing us to eliminate one side
 *   after every comparison.
 * - No HashMap is required.
 * - Two Pointer technique provides optimal performance.
 *
 * 🔍 Related Topics:
 * Arrays, Two Pointers, Binary Search
 *
 * ----------------------------------------
 * Author: Nishant Anand
 * Repository: LeetCode
 
 * Example:
 *   numbers=[2,7,11,15], target=9 -> [1,2].
 *
 * Complexity:
 *   O(n) time and O(1) auxiliary space.
 *
 */
public class Q167_TwoSumII_InputArrayIsSorted {

	public static void main(String[] args) {

		int[] numbers = new int[] { 2, 7, 11, 15 };
		int target = 9;

		int[] twoIndex = twoSum(numbers, target);

		System.out.println("Index 1: " + twoIndex[0]);
		System.out.println("Index 2: " + twoIndex[1]);
	}

	/**
	 * Finds the two numbers whose sum equals the target.
	 *
	 * Uses the Two Pointer technique to leverage the
	 * sorted nature of the input array.
	 *
	 * @param numbers Sorted input array
	 * @param target Desired target sum
	 * @return 1-based indices of the two numbers
	 */
	public static int[] twoSum(int[] numbers, int target) {

		// Pointer at beginning of array
		int left = 0;

		// Pointer at end of array
		int right = numbers.length - 1;

		int[] response = new int[2];

		// Continue until pointers cross
		while (left < right) {

			int sum = numbers[left] + numbers[right];

			// Sum is too large -> reduce larger value
			if (sum > target) {

				right--;

			}
			// Target found
			else if (sum == target) {

				// Convert to 1-based indexing
				response[0] = left + 1;
				response[1] = right + 1;

				break;

			}
			// Sum is too small -> increase smaller value
			else {

				left++;
			}
		}

		return response;
	}
}