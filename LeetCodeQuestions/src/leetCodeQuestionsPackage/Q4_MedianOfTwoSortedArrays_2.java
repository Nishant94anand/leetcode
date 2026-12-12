package leetCodeQuestionsPackage;

/**
 * 
 * LeetCode Q4 - Median of Two Sorted Arrays
 * 
 * 📘 Problem:
 * 
 * Given two sorted arrays nums1 and nums2, return the median of the two
 * sorted arrays.
 * 
 * The overall combined array must be considered sorted, but we should not
 * actually create the combined array.
 * 
 * 🧩 Example:
 * 
 * nums1 = [1, 2]
 * nums2 = [3]
 * 
 * Conceptually merged:
 * 
 * [1, 2, 3]
 * 
 * Median = 2
 * 
 * ⚙️ Approach:
 * 
 * This implementation uses two pointers to simulate the merge operation of
 * two sorted arrays.
 * 
 * Instead of actually creating the merged array, we maintain:
 * 
 *     ptr1 → current position in nums1
 *     ptr2 → current position in nums2
 * 
 * At every step, compare the next available elements from both arrays and
 * select the smaller one.
 * 
 * This selected element represents the next element in the conceptual
 * merged sorted array.
 * 
 * We continue this process only until the index/indices required to calculate
 * the median are reached.
 * 
 * Therefore, we do not need to process the complete merged array.
 * 
 * 🧠 Median Position:
 * 
 * Let:
 * 
 *     totalLength = nums1.length + nums2.length
 * 
 * If totalLength is odd:
 * 
 *     median index = totalLength / 2
 * 
 * Only one element is required.
 * 
 * If totalLength is even:
 * 
 *     left median index  = totalLength / 2 - 1
 *     right median index = totalLength / 2
 * 
 * The median is the average of these two elements.
 * 
 * 🔍 Two-Pointer Traversal:
 * 
 * Initially:
 * 
 *     ptr1 = -1
 *     ptr2 = -1
 * 
 * This means that neither array has contributed an element yet.
 * 
 * At every iteration:
 * 
 * 1. If nums1 is exhausted, take the next element from nums2.
 * 2. If nums2 is exhausted, take the next element from nums1.
 * 3. Otherwise, compare the next elements of both arrays and take the
 *    smaller one.
 * 
 * `achievedIndex` represents the index of the selected element in the
 * conceptual merged sorted array.
 * 
 * Once the required median position is reached, we stop processing.
 * 
 * 🧮 Complexity Analysis:
 * 
 * Let:
 * 
 *     n = nums1.length
 *     m = nums2.length
 * 
 * Time Complexity:
 * 
 *     O((n + m) / 2)
 * 
 * At most, we traverse until the middle of the conceptual merged array.
 * 
 * Asymptotically:
 * 
 *     O(n + m)
 * 
 * Space Complexity:
 * 
 *     O(1)
 * 
 * No merged array or additional collection is created.
 * 
 * ⚠️ Note:
 * 
 * This is the straightforward two-pointer / merge-style solution.
 * 
 * LeetCode Q4 has a more optimal Binary Search solution with:
 * 
 *     O(log(min(n, m)))
 * 
 * time complexity.
 * 
 * That approach will be implemented separately.
 * 
 * 🔍 Related Topics:
 * 
 * Array, Two Pointers, Binary Search, Divide and Conquer
 * 
 
 * Overview:
 *   Find the median of the logical merge of two sorted arrays.
 *
 */
public class Q4_MedianOfTwoSortedArrays_2 {

	/**
	 * Local testing harness.
	 * 
	 * @param args Command-line arguments
	 */
	public static void main(String[] args) {

		// Example:
		//
		// nums1 = [1, 2]
		// nums2 = [3]
		//
		// Conceptual merged array:
		//
		// [1, 2, 3]
		//
		// Median = 2

		int[] array1 = new int[] { 1, 2 };
		int[] array2 = new int[] { 3 };

		double median = findMedianSortedArrays(array1, array2);

		System.out.println("Median: " + median);
	}

	/**
	 * Finds the median of two sorted arrays using a two-pointer merge-style
	 * traversal.
	 * 
	 * The arrays themselves are not modified and no merged array is created.
	 * 
	 * The traversal stops as soon as the element(s) required for calculating
	 * the median are found.
	 * 
	 * @param nums1 First sorted array
	 * @param nums2 Second sorted array
	 * 
	 * @return Median of the combined sorted arrays
	 */
	public static double findMedianSortedArrays(int[] nums1, int[] nums2) {

		double median = 0;

		/*
		 * targetIndex1 and targetIndex2 represent the position(s) required
		 * to calculate the median in the conceptual merged array.
		 * 
		 * For odd length:
		 * 
		 *     [0, 1, 2, 3, 4]
		 *             ↑
		 *           index 2
		 * 
		 * Only targetIndex1 is required.
		 * 
		 * For even length:
		 * 
		 *     [0, 1, 2, 3]
		 *          ↑  ↑
		 *          1  2
		 * 
		 * Both targetIndex1 and targetIndex2 are required.
		 */
		int targetIndex1 = -1;
		int targetIndex2 = -1;

		/*
		 * ptr1 and ptr2 represent the last consumed element from each array.
		 * 
		 * Starting at -1 means no element has been consumed yet.
		 * 
		 * Therefore:
		 * 
		 *     ptr1 + 1 → next available element in nums1
		 *     ptr2 + 1 → next available element in nums2
		 */
		int ptr1 = -1;
		int ptr2 = -1;

		/*
		 * Index of the currently selected element in the conceptual merged
		 * sorted array.
		 */
		int achievedIndex = -1;

		int totalLength = nums1.length + nums2.length;

		boolean isEvenLength = totalLength % 2 == 0;

		/*
		 * Determine the median position(s).
		 */
		if (isEvenLength) {

			/*
			 * Example:
			 * 
			 * totalLength = 6
			 * 
			 * Median elements are at indices:
			 * 
			 *     2 and 3
			 */
			targetIndex2 = totalLength / 2;
			targetIndex1 = targetIndex2 - 1;

		} else {

			/*
			 * Example:
			 * 
			 * totalLength = 5
			 * 
			 * Median element is at index:
			 * 
			 *     2
			 */
			targetIndex1 = totalLength / 2;
		}

		/*
		 * Simulate merging the two sorted arrays.
		 * 
		 * We only need to traverse until the median position is reached,
		 * rather than constructing the complete merged array.
		 */
		while (ptr1 < nums1.length - 1 || ptr2 < nums2.length - 1) {

			double minNum = -1;

			/*
			 * Case 1:
			 * 
			 * nums1 is exhausted.
			 * 
			 * Therefore, the next element must come from nums2.
			 */
			if (ptr1 == nums1.length - 1) {

				ptr2++;
				minNum = nums2[ptr2];

				/*
				 * Case 2:
				 * 
				 * nums2 is exhausted.
				 * 
				 * Therefore, the next element must come from nums1.
				 */
			} else if (ptr2 == nums2.length - 1) {

				ptr1++;
				minNum = nums1[ptr1];

				/*
				 * Case 3:
				 * 
				 * Both arrays still contain elements.
				 * 
				 * Select the smaller of the next available elements.
				 */
			} else {

				if (nums1[ptr1 + 1] <= nums2[ptr2 + 1]) {

					ptr1++;
					minNum = nums1[ptr1];

				} else {

					ptr2++;
					minNum = nums2[ptr2];
				}
			}

			/*
			 * We have now selected one more element from the conceptual
			 * merged array.
			 */
			achievedIndex++;

			/*
			 * If this is the first median position, store the value.
			 * 
			 * For odd total length, this is the only value required.
			 */
			if (achievedIndex == targetIndex1) {

				median = minNum;

				if (!isEvenLength) {
					break;
				}
			}

			/*
			 * For even total length, the second median element is also
			 * required.
			 * 
			 * The median is the average of the two middle elements.
			 */
			if (achievedIndex == targetIndex2) {

				median = (median + minNum) / 2;

				break;
			}
		}

		return median;
	}
}