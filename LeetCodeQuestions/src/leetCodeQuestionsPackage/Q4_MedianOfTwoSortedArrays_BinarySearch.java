package leetCodeQuestionsPackage;

/**
 * LeetCode 4 - Median of Two Sorted Arrays.
 *
 * <p>
 * Given two sorted arrays, find the median of the two arrays combined without
 * actually merging them.
 * </p>
 *
 * <p>
 * This implementation uses binary search on the smaller array to find a valid
 * partition between the two arrays.
 * </p>
 *
 * <p>
 * The key idea is to divide the combined arrays into a left partition and a
 * right partition such that:
 * </p>
 *
 * <pre>
 * 1. Left partition contains exactly half of the elements
 *    (or one extra element when total length is odd).
 *
 * 2. Every element in the left partition is less than or equal to
 *    every element in the right partition.
 * </pre>
 *
 * <p>
 * Since the partition in the bigger array can be calculated from the partition
 * in the smaller array, binary search only needs to be performed on the
 * smaller array.
 * </p>
 *
 * <p>
 * Time Complexity: O(log(min(m, n)))
 * <br>
 * Space Complexity: O(1)
 * </p>
 *
 * @author Nishant
 
 * LeetCode Q4 - Median of Two Sorted Arrays (Binary Search)
 * ----------------------------------------
 *
 * Overview:
 *   Compute a median of two sorted arrays without merging them.
 *
 * Example:
 *   nums1=[1,3], nums2=[2] -> 2.
 *
 * Approach:
 *   Binary-search the smaller array for a valid partition, then read the boundary values.
 *
 */
public class Q4_MedianOfTwoSortedArrays_BinarySearch {

	public static void main(String[] args) {

		// Example 1:
		// int[] array1 = new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
		// int[] array2 = new int[] { 4 };

		// Example 2:
		// One-sided arrays. All elements of array1 are smaller than
		// all elements of array2.
		int[] array1 = new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		int[] array2 = new int[] { 21, 22, 23, 24, 25, 26 };

		double median = findMedianSortedArrays(array1, array2);

		System.out.println("Median: " + median);
	}

	/**
	 * Finds the median of two sorted arrays using binary search.
	 *
	 * <p>
	 * The smaller array is selected for binary search so that the search space
	 * is minimized and the required time complexity remains
	 * O(log(min(m, n))).
	 * </p>
	 *
	 * <p>
	 * For every possible partition of the smaller array, the corresponding
	 * partition of the bigger array is calculated using the required size of
	 * the combined left partition.
	 * </p>
	 *
	 * <p>
	 * A valid partition is found when:
	 * </p>
	 *
	 * <pre>
	 * smallerArray[left partition max] <= biggerArray[right partition min]
	 *
	 * biggerArray[left partition max] <= smallerArray[right partition min]
	 * </pre>
	 *
	 * <p>
	 * Once a valid partition is found:
	 * </p>
	 *
	 * <ul>
	 * <li>For odd total length, the maximum element of the left partition is
	 * the median.</li>
	 * <li>For even total length, the median is the average of the maximum
	 * element of the left partition and the minimum element of the right
	 * partition.</li>
	 * </ul>
	 *
	 * @param array1 First sorted array
	 * @param array2 Second sorted array
	 * @return Median of the two sorted arrays
	 */
	private static double findMedianSortedArrays(int[] array1, int[] array2) {

		/*
		 * Always perform binary search on the smaller array.
		 *
		 * This guarantees that the binary search complexity is:
		 *
		 * O(log(min(m, n)))
		 */
		int[] smallerArray;
		int[] biggerArray;

		if (array1.length <= array2.length) {
			smallerArray = array1;
			biggerArray = array2;
		} else {
			smallerArray = array2;
			biggerArray = array1;
		}

		int totalLength = smallerArray.length + biggerArray.length;

		/*
		 * Number of elements that must be present in the left partition.
		 *
		 * For odd total length, the left partition contains one extra element.
		 *
		 * Example:
		 *
		 * Total = 7  -> Left partition = 4
		 * Total = 8  -> Left partition = 4
		 */
		int leftPartLength = totalLength % 2 == 0 ? totalLength / 2 : (totalLength / 2) + 1;

		/*
		 * Binary search for the partition position in the smaller array.
		 *
		 * Here 'mid' represents the LAST index included in the left partition
		 * of the smaller array.
		 *
		 * Therefore:
		 *
		 * Number of elements taken from smallerArray = mid + 1
		 */
		int left = 0;
		int right = smallerArray.length - 1;

		/*
		 * These indices represent the maximum elements of the left partitions.
		 *
		 * -1 means that the corresponding array contributes zero elements
		 * to the left partition.
		 */
		int biggerArrayLeftPartitionMaxIndex = -1;
		int smallerArrayLeftPartitionMaxIndex = -1;

		while (left <= right) {

			/*
			 * Use the smaller array's partition as the binary-search variable.
			 */
			int mid = left + (right - left) / 2;

			/*
			 * Number of elements contributed by the smaller array to the
			 * combined left partition.
			 */
			int lengthFromSmallerArray = mid + 1;

			/*
			 * The total left partition must contain 'leftPartLength'
			 * elements.
			 *
			 * Therefore, the remaining elements must come from the
			 * bigger array.
			 */
			int lengthFromBiggerArray = leftPartLength - lengthFromSmallerArray;

			/*
			 * Since lengthFromBiggerArray represents the number of elements
			 * included from the bigger array's left partition, its maximum
			 * index is one less.
			 *
			 * -1 means the bigger array contributes zero elements.
			 */
			int biggerArrayMaxIndex = lengthFromBiggerArray - 1;

			/*
			 * Case 1:
			 *
			 * The largest element taken from the smaller array is greater
			 * than the first element excluded from the bigger array.
			 *
			 * Example:
			 *
			 * smaller left max = 23
			 * bigger right min  = 6
			 *
			 * This means we have taken too many elements from the smaller
			 * array. Its partition must move towards the left.
			 */
			if (biggerArrayMaxIndex + 1 < biggerArray.length
					&& smallerArray[mid] > biggerArray[biggerArrayMaxIndex + 1]) {

				right = mid - 1;

				/*
				 * Case 2:
				 *
				 * The largest element taken from the bigger array is greater
				 * than the first element excluded from the smaller array.
				 *
				 * This means we have taken too few elements from the smaller
				 * array. Its partition must move towards the right.
				 */
			} else if (mid + 1 < smallerArray.length && biggerArray[biggerArrayMaxIndex] > smallerArray[mid + 1]) {

				left = mid + 1;

				/*
				 * Both cross-partition conditions are satisfied.
				 *
				 * Therefore, we have found the correct partition.
				 */
			} else {

				biggerArrayLeftPartitionMaxIndex = biggerArrayMaxIndex;
				smallerArrayLeftPartitionMaxIndex = mid;

				break;
			}
		}

		/*
		 * If the loop did not find a valid partition, the correct partition
		 * lies completely outside the binary-search range.
		 *
		 * This happens in one-sided partition cases where one array
		 * contributes all its elements to the left partition or contributes
		 * none of them.
		 *
		 * Example:
		 *
		 * array1 = [1,2,3,4,5,6,7,8,9,10]
		 * array2 = [21,22,23,24,25,26]
		 *
		 * The required left partition can be formed entirely from array1.
		 *
		 * Another possibility is that the smaller array contributes zero
		 * elements and the entire left partition comes from the bigger array.
		 */
		if (biggerArrayLeftPartitionMaxIndex == -1 && smallerArrayLeftPartitionMaxIndex == -1) {

			/*
			 * right < 0 means the partition of the smaller array was pushed
			 * completely to the left.
			 *
			 * Therefore, the smaller array contributes zero elements to the
			 * left partition.
			 */
			if (right < 0) {

				biggerArrayLeftPartitionMaxIndex = leftPartLength - 1;

				/*
				 * Otherwise, the smaller array contributes all its elements to
				 * the left partition.
				 */
			} else {

				smallerArrayLeftPartitionMaxIndex = smallerArray.length - 1;

				biggerArrayLeftPartitionMaxIndex = leftPartLength - smallerArray.length - 1;
			}
		}

		/*
		 * At this point, the left partition has been successfully created.
		 *
		 * The maximum element of the complete left partition is the larger
		 * of the two left-partition maximum elements.
		 *
		 * A partition maximum index of -1 means that the corresponding
		 * array contributes no elements to the left partition.
		 */
		double median1;

		if (smallerArrayLeftPartitionMaxIndex == -1) {

			// Only the bigger array contributes to the left partition.
			median1 = biggerArray[biggerArrayLeftPartitionMaxIndex];

		} else if (biggerArrayLeftPartitionMaxIndex == -1) {

			// Only the smaller array contributes to the left partition.
			median1 = smallerArray[smallerArrayLeftPartitionMaxIndex];

		} else {

			// Both arrays contribute to the left partition.
			median1 = Math.max(biggerArray[biggerArrayLeftPartitionMaxIndex],
					smallerArray[smallerArrayLeftPartitionMaxIndex]);
		}

		/*
		 * For odd total length, the left partition contains one extra element.
		 *
		 * Therefore, its maximum element is directly the median.
		 */
		if (totalLength % 2 != 0) {
			return median1;
		}

		/*
		 * For even total length, we need the minimum element of the
		 * right partition as well.
		 *
		 * The median is:
		 *
		 * (max(left partition) + min(right partition)) / 2
		 */
		double median2;

		if (smallerArrayLeftPartitionMaxIndex + 1 >= smallerArray.length) {

			/*
			 * No element remains on the right side of the smaller array.
			 * Therefore, the next element must come from the bigger array.
			 */
			median2 = biggerArray[biggerArrayLeftPartitionMaxIndex + 1];

		} else if (biggerArrayLeftPartitionMaxIndex + 1 >= biggerArray.length) {

			/*
			 * No element remains on the right side of the bigger array.
			 * Therefore, the next element must come from the smaller array.
			 */
			median2 = smallerArray[smallerArrayLeftPartitionMaxIndex + 1];

		} else {

			/*
			 * Both arrays have elements remaining in their right partitions.
			 *
			 * The smaller of the two is the minimum element of the complete
			 * right partition.
			 */
			median2 = Math.min(smallerArray[smallerArrayLeftPartitionMaxIndex + 1],
					biggerArray[biggerArrayLeftPartitionMaxIndex + 1]);
		}

		return (median1 + median2) / 2;
	}
}