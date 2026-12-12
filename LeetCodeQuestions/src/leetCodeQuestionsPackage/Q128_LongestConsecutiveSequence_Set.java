package leetCodeQuestionsPackage;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode Q128 - Longest Consecutive Sequence (HashSet Approach)
 * ----------------------------------------
 * 📘 Overview:
 * Given an unsorted array of integers, return the length of the
 * longest consecutive elements sequence.
 *
 * The solution must run in O(n) time.
 *
 * 🧩 Examples:
 * Input  : [100,4,200,1,3,2]
 * Output : 4
 *
 * Explanation:
 * Longest consecutive sequence is:
 * [1,2,3,4]
 *
 * Length = 4
 *
 * Input  : [0,3,7,2,5,8,4,6,0,1]
 * Output : 9
 *
 * Explanation:
 * Longest consecutive sequence is:
 * [0,1,2,3,4,5,6,7,8]
 *
 * Length = 9
 *
 * ⚙️ Approach:
 * 1. Insert all numbers into a HashSet.
 *
 * 2. Iterate through every unique number.
 *
 * 3. A number is considered a sequence start only if:
 *
 *      (num - 1) does NOT exist in the set.
 *
 * 4. Once a sequence start is found:
 *    Keep expanding forward:
 *
 *      num + 1
 *      num + 2
 *      num + 3
 *      ...
 *
 *    until the sequence breaks.
 *
 * 5. Track the maximum sequence length found.
 *
 * 🧮 Complexity Analysis:
 * Time  : O(n)
 * Space : O(n)
 *
 * 🧠 Why Is This O(n) Despite Nested Loops?
 *
 * At first glance:
 *
 *      for (...)
 *          while (...)
 *
 * appears to be O(n²).
 *
 * However:
 *
 * - Every element participates in the outer loop exactly once.
 * - Sequence expansion begins ONLY from sequence starts.
 * - Every number can be expanded through at most one sequence.
 *
 * Example:
 *
 *      [1,2,3,4,5]
 *
 * Only "1" is considered a sequence start.
 *
 * Expansion:
 *
 *      1 -> 2 -> 3 -> 4 -> 5
 *
 * Numbers 2,3,4,5 never start another traversal.
 *
 * Therefore:
 *
 *      Outer Loop Work = O(n)
 *      All While Loops Combined = O(n)
 *
 * Total:
 *
 *      O(n) + O(n)
 *      = O(n)
 *
 * 🧠 Key Insights:
 * - Consecutive sequences should only be explored from their starting point.
 * - If (num - 1) exists, then some earlier number will already explore this sequence.
 * - If left number (num-1) does not exist, it means current num is the start of a new sequence.
 * - HashSet provides O(1) average lookup time.
 * - Duplicate values are automatically eliminated by the HashSet.
 *
 * 🔍 Related Topics:
 * Arrays, HashSet, Hashing
 *
 * ----------------------------------------
 * Author: Nishant Anand
 * Repository: LeetCode
 
 * Complexity:
 *   Expected O(n) time and O(n) auxiliary space under hash-set assumptions.
 *
 */
public class Q128_LongestConsecutiveSequence_Set {

	public static void main(String[] args) {

		int[] nums = new int[] { 100, 4, 200, 1, 3, 2 };

		int len = longestConsecutive(nums);

		System.out.println("Longest Consecutive sequence length: " + len);
	}

	/**
	 * Returns the length of the longest consecutive sequence.
	 *
	 * Uses a HashSet to achieve O(n) average time complexity.
	 *
	 * @param nums Input array
	 * @return Length of the longest consecutive sequence
	 */
	private static int longestConsecutive(int[] nums) {

		// Stores unique numbers for O(1) average lookups.
		Set<Integer> numSet = new HashSet<>();

		for (int num : nums) {
			numSet.add(num);
		}

		int longest = 0;

		// Iterate through every unique number.
		for (int num : numSet) {

			/*
			 * Only begin sequence expansion if this number
			 * is the start of a sequence.
			 *
			 * Example:
			 * For sequence [1,2,3,4]
			 *
			 * 1 => Start (0 does not exist)
			 * 2 => Not Start (1 exists)
			 * 3 => Not Start (2 exists)
			 * 4 => Not Start (3 exists)
			 */
			if (!numSet.contains(num - 1)) {

				int length = 1;

				/*
				 * Expand forward while consecutive numbers exist.
				 *
				 * Example:
				 *
				 * num = 1
				 *
				 * Check:
				 * 2
				 * 3
				 * 4
				 * ...
				 */
				while (numSet.contains(num + length)) {
					length++;
				}

				// Update longest sequence found so far.
				longest = Math.max(longest, length);
			}
		}

		return longest;
	}
}