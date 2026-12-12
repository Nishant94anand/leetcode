package leetCodeQuestionsPackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * LeetCode Q15 - 3Sum
 *
 * 📘 Problem Statement:
 *
 * Given an integer array nums, return all the unique triplets
 * [nums[i], nums[j], nums[k]] such that:
 *
 * nums[i] + nums[j] + nums[k] == 0
 *
 * The returned solution set must not contain duplicate triplets.
 *
 * 🧩 Example 1:
 *
 * Input:
 *
 * [-1,0,1,2,-1,-4]
 *
 * Output:
 *
 * [[-1,-1,2],[-1,0,1]]
 *
 * Explanation:
 *
 * -1 + -1 + 2 = 0
 *
 * -1 + 0 + 1 = 0
 *
 * 🧩 Example 2:
 *
 * Input:
 *
 * [0,1,1]
 *
 * Output:
 *
 * []
 *
 * 🧩 Example 3:
 *
 * Input:
 *
 * [0,0,0]
 *
 * Output:
 *
 * [[0,0,0]]
 *
 * ⚙️ Approach:
 *
 * 1. Sort the array.
 *
 * 2. Fix the first element of the triplet.
 *
 * 3. Use Two Pointers to find the remaining two numbers.
 *
 *      Left Pointer
 *              →
 *
 * Fixed Number
 *
 *                      ←
 *                Right Pointer
 *
 * Since the array is sorted:
 *
 * sum < target
 *      Move Left
 *
 * sum > target
 *      Move Right
 *
 * sum == target
 *      Triplet Found
 *
 * Duplicate values are skipped to ensure unique triplets.
 *
 * 🧩 Dry Run:
 *
 * Input:
 *
 * [-1,0,1,2,-1,-4]
 *
 * After Sorting:
 *
 * [-4,-1,-1,0,1,2]
 *
 * Fix:
 *
 * -4
 *
 * Target = 4
 *
 * No valid pair.
 *
 * -----------------------------------
 *
 * Fix:
 *
 * -1
 *
 * Target = 1
 *
 * Pair:
 *
 * -1 + 2 = 1
 *
 * Triplet:
 *
 * [-1,-1,2]
 *
 * Continue...
 *
 * Pair:
 *
 * 0 + 1 = 1
 *
 * Triplet:
 *
 * [-1,0,1]
 *
 * 🧮 Complexity Analysis:
 *
 * Sorting : O(N log N)
 *
 * Two Pointer Scan:
 *
 * O(N²)
 *
 * Overall:
 *
 * O(N²)
 *
 * Space:
 *
 * O(1)
 *
 * (Ignoring output list.)
 *
 * 🧠 Key Insights:
 *
 * - Sorting enables the Two Pointer technique.
 * - Duplicate values for the first element must be skipped.
 * - Duplicate values for the left pointer must also be skipped.
 * - Right pointer duplicates are automatically handled because
 *   only the left pointer moves after finding a valid triplet.
 * - Once the array is sorted, HashSet is unnecessary.
 *
 * 🔍 Related Topics:
 *
 * Arrays, Sorting, Two Pointers
 *
 * Author: Nishant Anand
 * Repository: DSA Learning
 
 * Overview:
 *   Find all distinct triplets of array values that add up to zero.
 *
 * Example:
 *   nums=[-1,0,1,2,-1,-4] -> [[-1,-1,2],[-1,0,1]].
 *
 * Complexity:
 *   O(n^2) scanning time; sorting costs O(n log n); output storage depends on result size.
 *
 */
public class Q15_3Sum {

	/**
	 * Demonstrates the 3Sum solution.
	 *
	 * @param args Command-line arguments
	 */
	public static void main(String[] args) {

		System.out.println("Three Sum");

//		int[] nums = new int[] { -1, 0, 1, 2, -1, -4 };

		int[] nums = new int[] { -3, -3, -3, -3, 2, 6, 6 };

		List<List<Integer>> response = threeSum(nums);

		System.out.println(response);
	}

	/**
	 * Returns all unique triplets whose sum equals zero.
	 *
	 * Uses Sorting + Two Pointer technique.
	 *
	 * @param nums Input array
	 *
	 * @return List of unique triplets
	 */
	public static List<List<Integer>> threeSum(int[] nums) {

		List<List<Integer>> response = new ArrayList<>();

		/*
		 * At least three numbers are required to form a triplet.
		 */
		if (nums.length < 3) {
			return response;
		}

		/*
		 * Sorting enables efficient two pointer traversal.
		 */
		Arrays.sort(nums);

		/*
		 * Early exit.
		 *
		 * If all numbers are positive or all are negative,
		 * a zero-sum triplet cannot exist.
		 */
		if (nums[0] > 0 || nums[nums.length - 1] < 0) {
			return response;
		}

		/*
		 * Fix the first element of the triplet.
		 */
		for (int i = 0; i < nums.length - 2; ++i) {

			/*
			 * Skip duplicate first elements to avoid
			 * duplicate triplets.
			 */
			if (i > 0 && nums[i] == nums[i - 1]) {
				continue;
			}

			int num1 = nums[i];

			int target = -num1;

			int left = i + 1;

			int right = nums.length - 1;

			/*
			 * Search for two numbers whose sum equals target.
			 */
			while (left < right) {

				/*
				 * Skip duplicate values for the left pointer.
				 *
				 * This prevents duplicate triplets from being added.
				 */
				if (left - i > 1 && nums[left] == nums[left - 1]) {
					left++;
					continue;
				}

				int num2 = nums[left];

				int num3 = nums[right];

				int sum = num2 + num3;

				if (sum < target) {

					/*
					 * Need a larger sum.
					 */
					left++;

				} else if (sum > target) {

					/*
					 * Need a smaller sum.
					 */
					right--;

				} else {

					/*
					 * Valid triplet found.
					 */
					response.add(List.of(num1, num2, num3));

					/*
					 * Continue searching for other valid pairs.
					 */
					left++;
				}
			}
		}

		return response;
	}
}