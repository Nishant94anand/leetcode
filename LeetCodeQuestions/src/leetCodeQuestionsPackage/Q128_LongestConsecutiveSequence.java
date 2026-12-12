package leetCodeQuestionsPackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode Q128 - Longest Consecutive Sequence (Interval Merge Approach)
 * ----------------------------------------
 * 📘 Overview:
 * Given an unsorted array of integers, return the length of the
 * longest consecutive sequence.
 *
 * This solution uses a custom interval-merging strategy rather than
 * the standard HashSet sequence-start approach.
 *
 * Every consecutive sequence is represented as:
 *
 *      Sequence Start <-> Sequence End
 *
 * Example:
 *
 *      [1,2,3,4]
 *
 * is represented internally as:
 *
 *      1 <-> 4
 *
 * using a bidirectional map.
 *
 * 🧩 Examples:
 * Input  : [100,4,200,1,3,2]
 * Output : 4
 *
 * Explanation:
 *
 *      1,2,3,4
 *
 * forms the longest consecutive sequence.
 *
 * ⚙️ Approach:
 *
 * Process numbers one-by-one.
 *
 * For every new number:
 *
 * 1. Ignore duplicates.
 *
 * 2. Check whether the number extends an existing sequence.
 *
 *      Example:
 *
 *      Existing:
 *          1 <-> 4
 *
 *      New Number:
 *          5
 *
 *      Update:
 *          1 <-> 5
 *
 * 3. Check whether this number bridges two sequences.
 *
 *      Existing:
 *          1 <-> 4
 *          6 <-> 9
 *
 *      New Number:
 *          5
 *
 *      Merge:
 *          1 <-> 9
 *
 * 4. Track the longest interval length encountered.
 *
 * 🧮 Complexity Analysis:
 * Time  : O(n)
 * Space : O(n)
 *
 * 🧠 Key Insights:
 * - Every sequence is represented only by its boundaries.
 * - Individual sequence elements are never stored.
 * - Duplicate numbers are ignored.
 * - Sequences can grow or merge dynamically.
 *
 * 🔍 Related Topics:
 * HashMap, Interval Merging, Hashing
 *
 * ----------------------------------------
 * Author: Nishant Anand
 * Repository: LeetCode
 
 * Complexity:
 *   Expected O(n) time and O(n) auxiliary space under hash-map assumptions.
 *
 */
public class Q128_LongestConsecutiveSequence {

	public static void main(String[] args) {

		int[] nums = new int[] { 100, 4, 200, 1, 3, 2 };

		int len = longestConsecutive(nums);

		System.out.println("Longest Consecutive sequence length: " + len);
	}

	/**
	 * Returns the length of the longest consecutive sequence.
	 *
	 * Uses a custom interval-merging approach backed by a
	 * bidirectional map.
	 *
	 * @param nums Input array
	 * @return Length of the longest consecutive sequence
	 */
	public static int longestConsecutive(int[] nums) {

		// Handle empty and singleton arrays.
		if (nums.length < 2) {
			return nums.length;
		}

		BidirectionalIntegerMap biMap = new BidirectionalIntegerMap();

		/*
		 * Tracks numbers already processed.
		 *
		 * Example:
		 * [1,2,2,3]
		 *
		 * Second occurrence of 2 should not contribute
		 * to sequence length.
		 */
		Set<Integer> coveredNums = new HashSet<>();

		for (int num : nums) {

			// Ignore duplicates.
			if (coveredNums.contains(num)) {
				continue;
			}

			Integer seqBase;

			/*
			 * Check whether this number extends an
			 * existing sequence.
			 *
			 * Example:
			 *
			 * Existing:
			 *      1 <-> 4
			 *
			 * New Number:
			 *      5
			 *
			 * Update:
			 *      1 <-> 5
			 */
			if (biMap.containsValue(num - 1)) {

				seqBase = biMap.getFromValue(num - 1);

				biMap.updateValueOfKey(seqBase, num);

			} else {

				/*
				 * No sequence ends at num - 1.
				 *
				 * Start a new sequence:
				 *
				 *      num <-> num
				 */
				seqBase = num;

				biMap.put(num, num);
			}

			/*
			 * Check whether this number bridges two sequences.
			 *
			 * Example:
			 *
			 *      1 <-> 4
			 *      6 <-> 9
			 *
			 * New Number:
			 *      5
			 *
			 * Merge:
			 *      1 <-> 9
			 */
			if (biMap.containsKey(num + 1)) {

				int value = biMap.getFromKey(num + 1);

				// Remove second interval.
				biMap.removeKey(num + 1);

				// Extend first interval.
				biMap.updateValueOfKey(seqBase, value);
			}

			coveredNums.add(num);
		}

		return biMap.getMaxDiff();
	}
}

/**
 * Maintains interval boundaries in both directions.
 *
 * Example:
 *
 *      1 <-> 4
 *
 * Stored as:
 *
 *      keyToValue:
 *          1 -> 4
 *
 *      valueToKey:
 *          4 -> 1
 *
 * This allows:
 *
 *      Start -> End lookup
 *      End -> Start lookup
 *
 * both in O(1) average time.
 */
class BidirectionalIntegerMap {

	/**
	 * Stores maximum interval length discovered so far.
	 */
	private int maxDiff;

	/**
	 * Start -> End mapping.
	 */
	private Map<Integer, Integer> keyToValue;

	/**
	 * End -> Start mapping.
	 */
	private Map<Integer, Integer> valueToKey;

	public BidirectionalIntegerMap() {

		maxDiff = -1;

		keyToValue = new HashMap<>();
		valueToKey = new HashMap<>();
	}

	/**
	 * Creates a new interval.
	 *
	 * Example:
	 *
	 *      put(5, 5)
	 *
	 * represents:
	 *
	 *      5 <-> 5
	 */
	public void put(int key, int value) {

		updateMaxDiff(key, value);

		keyToValue.put(key, value);
		valueToKey.put(value, key);
	}

	/**
	 * Returns interval end for a given start.
	 */
	public Integer getFromKey(int key) {
		return keyToValue.get(key);
	}

	/**
	 * Returns interval start for a given end.
	 */
	public Integer getFromValue(int value) {
		return valueToKey.get(value);
	}

	/**
	 * Removes an interval using its start boundary.
	 *
	 * Example:
	 *
	 *      6 <-> 9
	 *
	 * removes:
	 *
	 *      6 -> 9
	 *      9 -> 6
	 */
	public void removeKey(int key) {

		Integer value = keyToValue.get(key);

		if (value != null && valueToKey.containsKey(value)) {

			keyToValue.remove(key);
			valueToKey.remove(value);
		}
	}

	/**
	 * Checks whether a sequence starts at the given value.
	 */
	public boolean containsKey(int key) {
		return keyToValue.containsKey(key);
	}

	/**
	 * Checks whether a sequence ends at the given value.
	 */
	public boolean containsValue(int value) {
		return valueToKey.containsKey(value);
	}

	/**
	 * Updates the end boundary of an interval.
	 *
	 * Example:
	 *
	 * Before:
	 *      1 <-> 4
	 *
	 * Update:
	 *      updateValueOfKey(1, 5)
	 *
	 * After:
	 *      1 <-> 5
	 */
	public void updateValueOfKey(int key, int value) {

		if (!keyToValue.containsKey(key)) {
			return;
		}

		updateMaxDiff(key, value);

		int originalValue = keyToValue.get(key);

		keyToValue.put(key, value);

		valueToKey.remove(originalValue);

		valueToKey.put(value, key);
	}

	/**
	 * Returns longest interval length discovered.
	 */
	public int getMaxDiff() {
		return maxDiff;
	}

	/**
	 * Updates maximum sequence length.
	 *
	 * Interval:
	 *
	 *      start -> end
	 *
	 * Length:
	 *
	 *      end - start + 1
	 */
	private void updateMaxDiff(int key, int value) {

		maxDiff = Math.max(value - key + 1, maxDiff);
	}
}