
package leetCodeQuestionsPackage;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode Q904 - Fruit Into Baskets
 * ----------------------------------------
 *
 * Overview:
 * Given an integer array fruits, where fruits[i] represents
 * the type of fruit on the ith tree, find the maximum number
 * of fruits that can be collected.
 *
 * Rules:
 *   1. We have exactly two baskets.
 *   2. Each basket can hold only one type of fruit.
 *   3. We must collect fruits from consecutive trees.
 *   4. We may start at any index but cannot skip trees.
 *
 * Essentially, find the length of the longest contiguous
 * subarray containing at most 2 distinct elements.
 *
 * Example:
 * Input:
 *   fruits = [1, 2, 3, 2, 2]
 *
 * Output:
 *   4
 *
 * Explanation:
 *   [1, 2]       -> 2 fruits, 2 distinct types
 *   [2, 3, 2, 2] -> 4 fruits, 2 distinct types
 *
 *   The longest valid subarray is [2, 3, 2, 2].
 *
 *   Maximum Fruits = 4
 *
 * Approach:
 * Variable-Size Sliding Window + Frequency HashMap
 *
 * 1. Maintain two pointers:
 *
 *      left  = Starting index of the current window.
 *      right = Ending index of the current window.
 *
 * 2. Maintain a HashMap<Integer, Integer>:
 *
 *      Key   = Fruit type.
 *      Value = Frequency of that fruit type in the window.
 *
 * 3. Expand the window by processing fruits[right].
 *
 * 4. If the incoming fruit type already exists:
 *
 *      - Increment its frequency in the HashMap.
 *      - The number of distinct types remains unchanged.
 *
 * 5. If the incoming fruit type is new:
 *
 *      - Check whether the current window already contains
 *        2 distinct fruit types.
 *
 *      - If it does, shrink the window from the left:
 *
 *          a. Read fruits[left].
 *          b. Decrease its frequency in the HashMap.
 *          c. Remove the entry if its frequency becomes zero.
 *          d. Increment left.
 *
 *      - Continue shrinking until fewer than 2 distinct
 *        fruit types remain in the window.
 *
 *      - Insert the incoming fruit type with frequency 1.
 *
 * 6. After processing the incoming fruit, the window is valid
 *    and contains at most 2 distinct fruit types.
 *
 * 7. Update the maximum valid window length:
 *
 *      maxFruits = max(maxFruits, right - left + 1)
 *
 * 8. Continue until every element has been processed.
 *
 * Sliding Window Invariant:
 *
 *   - The window [left, right] contains at most 2 distinct
 *     fruit types after each iteration.
 *
 *   - Every frequency in the HashMap is positive.
 *
 *   - The HashMap stores exactly the fruit types currently
 *     present in the window.
 *
 *   - The right pointer moves forward one step per iteration.
 *
 *   - The left pointer moves only forward and never backward.
 *
 * Dry Run:
 *
 *   fruits = [1, 2, 3, 2, 2]
 *
 *   right  fruit  window        frequencyMap  maxFruits
 *   ---------------------------------------------------
 *     0      1    [1]           {1=1}              1
 *     1      2    [1,2]         {1=1,2=1}          2
 *     2      3    [2,3]         {2=1,3=1}          2
 *     3      2    [2,3,2]       {2=2,3=1}          3
 *     4      2    [2,3,2,2]     {2=3,3=1}          4
 *
 *   At right = 2:
 *
 *      Incoming fruit = 3
 *      Existing window = [1, 2]
 *
 *      Since 3 is a new type and two types already exist,
 *      remove fruit 1 from the left.
 *
 *      The window becomes [2].
 *      Insert fruit 3.
 *
 *      New valid window = [2, 3].
 *
 *   Final Answer = 4
 *
 * Important Observation:
 *
 *   Unlike the conventional approach, which inserts the
 *   incoming element first and then shrinks the window,
 *   this implementation shrinks BEFORE inserting a third
 *   distinct fruit type.
 *
 *   Both approaches are correct.
 *
 *   This implementation maintains the at-most-two-types
 *   invariant before and after every completed iteration.
 *
 * Complexity:
 * Let N = Number of trees.
 *
 * Time Complexity: O(N) expected
 *
 *   - The right pointer traverses the array once.
 *   - The left pointer advances at most N times in total.
 *   - Each HashMap operation takes O(1) expected time.
 *
 *   Although a while loop exists inside the for loop,
 *   the algorithm is not O(N^2).
 *
 *   Total pointer movements are bounded by O(2N).
 *
 * Space Complexity: O(1)
 *
 *   - The HashMap stores at most 2 fruit types.
 *   - Each frequency requires constant additional space.
 *   - No additional arrays or variable-size collections
 *     are created.
 *
 * Edge Cases:
 *
 *   1. Empty array:
 *      fruits = []
 *      Output = 0
 *
 *   2. Only one fruit type:
 *      fruits = [1, 1, 1]
 *      Output = 3
 *
 *   3. Exactly two fruit types:
 *      fruits = [1, 2, 1, 2]
 *      Output = 4
 *
 *   4. Three distinct fruit types:
 *      fruits = [1, 2, 3]
 *      Output = 2
 *
 *   5. Repeated fruit types after a new type:
 *      fruits = [1, 2, 3, 2, 2]
 *      Output = 4
 *
 * Related Topics:
 *   Sliding Window, Two Pointers, HashMap, Frequency Counting
 */

public class Q904_FruitIntoBaskets {

	public static void main(String[] args) {

		int[] fruits = new int[] { 1, 2, 3, 2, 2 };

		System.out.println(totalFruit(fruits));
	}

	/**
	 * Finds the longest contiguous subarray containing
	 * at most two distinct fruit types.
	 *
	 * @param fruits Array representing fruit types.
	 * @return Maximum number of fruits that can be collected.
	 */
	public static int totalFruit(int[] fruits) {

		// Fruit Type -> Frequency in the current window
		Map<Integer, Integer> typeFrequencyMap = new HashMap<>();

		int left = 0, maxFruits = 0;

		for (int right = 0; right < fruits.length; ++right) {

			int fruitType = fruits[right];

			if (typeFrequencyMap.containsKey(fruitType)) {

				// Existing fruit type: increase its frequency.
				typeFrequencyMap.put(fruitType, typeFrequencyMap.get(fruitType) + 1);

			} else {

				// New fruit type:
				// Make room if two types are already present.
				while (typeFrequencyMap.size() >= 2) {

					int leftFruitType = fruits[left++];

					reduceFrequencyOfFruit(typeFrequencyMap, leftFruitType);
				}

				// Insert the new fruit type.
				typeFrequencyMap.put(fruitType, 1);
			}

			// At this point, the window contains at most
			// two distinct fruit types.
			maxFruits = Math.max(maxFruits, right - left + 1);
		}

		return maxFruits;
	}

	/**
	 * Decreases the frequency of a fruit type.
	 *
	 * Removes the type from the HashMap if its frequency
	 * becomes zero.
	 *
	 * @param typeFrequencyMap Current fruit frequency map.
	 * @param leftFruitType    Fruit type being removed.
	 */
	private static void reduceFrequencyOfFruit(Map<Integer, Integer> typeFrequencyMap, int leftFruitType) {

		if (!typeFrequencyMap.containsKey(leftFruitType)) {
			return;
		}

		int newFreq = typeFrequencyMap.get(leftFruitType) - 1;

		if (newFreq > 0) {

			typeFrequencyMap.put(leftFruitType, newFreq);

		} else {

			typeFrequencyMap.remove(leftFruitType);
		}
	}
}
