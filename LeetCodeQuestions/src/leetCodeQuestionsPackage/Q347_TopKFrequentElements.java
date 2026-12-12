package leetCodeQuestionsPackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

/**
 * LeetCode Q347 - Top K Frequent Elements
 * ----------------------------------------
 * 📘 Overview:
 * Given an integer array and an integer k, return the k most frequent
 * elements. The answer may be returned in any order.
 *
 * This solution uses a Bucket Sort based approach to achieve
 * linear time complexity.
 *
 * 🧩 Examples:
 * Input  : nums = [1,1,1,2,2,3], k = 2
 * Output : [1,2]
 *
 * Input  : nums = [1], k = 1
 * Output : [1]
 *
 * ⚙️ Approach:
 * 1. Build a frequency map:
 *    Number -> Frequency
 *
 * 2. Create a bucket array where:
 *    Index = Frequency
 *    Value = List of numbers having that frequency
 *
 * 3. Traverse buckets from highest frequency to lowest.
 *
 * 4. Collect elements until k elements have been added.
 *
 * 🧮 Complexity Analysis:
 * Time  : O(n)
 * Space : O(n)
 *
 * 🧠 Key Insights:
 * - Maximum frequency of any element can never exceed array length.
 * - Frequency itself can be used as an index.
 * - Bucket Sort avoids the need for a Priority Queue / Heap.
 *
 * 🔍 Related Topics:
 * HashMap, Bucket Sort, Arrays, Frequency Counting
 *
 * ----------------------------------------
 * Author: Nishant Anand
 * Repository: LeetCode
 
 * Example:
 *   nums=[1,1,1,2,2,3], k=2 -> [1,2] in any order.
 *
 * Complexity:
 *   Expected O(n) time; O(n) auxiliary space including frequency buckets.
 *
 */
public class Q347_TopKFrequentElements {

	public static void main(String[] args) {
		int[] arr = new int[] { 1, 2, 1, 2, 1, 2, 3, 1, 3, 2 };
		int k = 2;

		int[] freq = topKFrequent(arr, k);

		System.out.println("\n== Freq ==\n");

		for (int f : freq) {
			System.out.println(f);
		}
	}

	/**
	 * Returns the k most frequent elements from the given array.
	 *
	 * Uses:
	 * - Frequency HashMap
	 * - Bucket Sort
	 *
	 * @param nums Input array
	 * @param k Number of most frequent elements required
	 * @return Array containing top k frequent elements
	 */
	public static int[] topKFrequent(int[] nums, int k) {
		int len = nums.length;

		// Build Number -> Frequency map
		Map<Integer, Integer> numToFreqMap = createFreqHashMap(nums);

		/*
		 * Maximum possible frequency of any number is array length.
		 *
		 * Bucket Index  -> Frequency
		 * Bucket Value  -> Numbers having that frequency
		 *
		 * Example:
		 * freqArray[3] = [5, 7]
		 *
		 * Means:
		 * Numbers 5 and 7 both occur 3 times.
		 */
		List<Integer>[] freqArray = new ArrayList[len + 1];

		// Populate bucket array
		for (Entry<Integer, Integer> entry : numToFreqMap.entrySet()) {
			int num = entry.getKey();
			int freq = entry.getValue();

			if (freqArray[freq] == null) {
				freqArray[freq] = new ArrayList<Integer>();
			}

			freqArray[freq].add(num);
		}

		int[] response = new int[k];
		int responseIndex = 0;

		// Traverse buckets from highest frequency to lowest
		for (int i = freqArray.length - 1; i > 0 && responseIndex < k; --i) {

			if (freqArray[i] != null) {

				for (int num : freqArray[i]) {
					if (responseIndex >= k) {
						break;
					}
					response[responseIndex++] = num;
				}
			}
		}

		return response;
	}

	/**
	 * Builds a frequency map.
	 *
	 * Key   -> Number
	 * Value -> Number of occurrences
	 *
	 * @param nums Input array
	 * @return Frequency map
	 */
	private static Map<Integer, Integer> createFreqHashMap(int[] nums) {
		Map<Integer, Integer> numToFreqMap = new HashMap<>();

		for (int num : nums) {

			if (!numToFreqMap.containsKey(num)) {
				numToFreqMap.put(num, 1);
			} else {
				numToFreqMap.put(num, numToFreqMap.get(num) + 1);
			}
		}

		return numToFreqMap;
	}
}