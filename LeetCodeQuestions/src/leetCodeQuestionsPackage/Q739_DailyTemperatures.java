package leetCodeQuestionsPackage;

import java.util.Stack;

/**
 *
 * LeetCode Q739 - Daily Temperatures
 *
 * 📘 Problem Statement:
 *
 * Given an array of daily temperatures, return an array such that:
 *
 * answer[i] = number of days after day i until a warmer temperature occurs.
 *
 * If no warmer temperature exists in the future, answer[i] = 0.
 *
 * 🧩 Example:
 *
 * Input:
 *
 * [73,74,75,71,69,72,76,73]
 *
 * Output:
 *
 * [1,1,4,2,1,1,0,0]
 *
 * Explanation:
 *
 * Day 0 -> 73
 * Next warmer temperature is 74 after 1 day.
 *
 * Day 1 -> 74
 * Next warmer temperature is 75 after 1 day.
 *
 * Day 2 -> 75
 * Next warmer temperature is 76 after 4 days.
 *
 * Day 6 -> 76
 * No warmer temperature exists.
 *
 * Therefore answer = 0.
 *
 * ⚙️ Approach:
 *
 * Traverse from right to left.
 *
 * Maintain a stack containing indices of temperatures.
 *
 * The stack is maintained in decreasing temperature order.
 *
 * For every temperature:
 *
 * 1. Remove all temperatures that are less than or equal to the current
 *    temperature.
 *
 * 2. The first remaining index on the stack represents the next warmer day.
 *
 * 3. Store the distance.
 *
 * 4. Push the current index.
 *
 * This allows every element to be pushed and popped at most once.
 *
 * 🧩 Dry Run:
 *
 * Input:
 *
 * [73,74,75,71,69,72,76,73]
 *
 * Start from the right:
 *
 * i = 7 -> 73
 *
 * Stack = []
 *
 * No warmer day exists.
 *
 * answer[7] = 0
 *
 * Push index 7
 *
 * Stack = [7]
 *
 * --------------------------------------------------
 *
 * i = 6 -> 76
 *
 * Pop 73 because 73 <= 76
 *
 * Stack becomes empty
 *
 * answer[6] = 0
 *
 * Push index 6
 *
 * Stack = [6]
 *
 * --------------------------------------------------
 *
 * i = 5 -> 72
 *
 * Stack top = 76
 *
 * Next warmer day found at index 6
 *
 * answer[5] = 6 - 5 = 1
 *
 * Push index 5
 *
 * Stack = [6, 5]
 *
 * Continue similarly...
 *
 * Final Output:
 *
 * [1,1,4,2,1,1,0,0]
 *
 * 🧮 Complexity Analysis:
 *
 * Time  : O(N)
 *
 * Each index is pushed exactly once and popped at most once.
 *
 * Space : O(N)
 *
 * Stack may contain all indices in the worst case.
 *
 * 🧠 Key Insights:
 *
 * - Classic Monotonic Stack problem.
 * - Stack stores indices, not temperatures.
 * - Indices allow direct calculation of day difference.
 * - Traversing from right to left makes future information available.
 * - Every element participates in at most one push and one pop.
 *
 * 🔍 Related Topics:
 *
 * Stack, Monotonic Stack, Next Greater Element,
 * Stock Span, Largest Rectangle in Histogram
 *
 * Author: Nishant Anand
 * Repository: DSA Learning
 
 * Overview:
 *   For each day return days until a future warmer temperature, or zero.
 *
 * Complexity:
 *   O(n) time and O(n) auxiliary stack space.
 *
 */
public class Q739_DailyTemperatures {

	/**
	 * Demonstrates Daily Temperatures solution.
	 *
	 * @param args Command-line arguments
	 */
	public static void main(String[] args) {

		int[] temperatures =
				new int[] {73, 74, 75, 71, 69, 72, 76, 73};

		int[] nextHigh =
				dailyTemperatures(temperatures);

		for (int days : nextHigh) {

			System.out.println(days);
		}
	}

	/**
	 * Computes the number of days until a warmer temperature occurs.
	 *
	 * Uses a monotonic decreasing stack of indices.
	 *
	 * @param temperatures Daily temperatures
	 *
	 * @return Days until next warmer temperature
	 */
	public static int[] dailyTemperatures(int[] temperatures) {

		int len = temperatures.length;

		int[] nextHigh = new int[len];

		/*
		 * Stores indices of temperatures.
		 *
		 * Temperatures represented by these indices remain
		 * in decreasing order from bottom to top.
		 */
		Stack<Integer> indexStack = new Stack<>();

		int i = len - 1;

		/*
		 * Traverse from right to left.
		 *
		 * This allows us to process future temperatures first.
		 */
		while (i >= 0) {

			/*
			 * Current temperature is smaller than the temperature
			 * represented by the stack top.
			 *
			 * Therefore stack top is the next warmer day.
			 */
			if (indexStack.isEmpty()
					|| temperatures[indexStack.peek()] > temperatures[i]) {

				if (indexStack.isEmpty()) {

					/*
					 * No warmer day exists.
					 */
					nextHigh[i] = 0;

				} else {

					/*
					 * Distance to next warmer day.
					 */
					nextHigh[i] =
							indexStack.peek() - i;
				}

				/*
				 * Current day may become the next warmer day
				 * for temperatures to its left.
				 */
				indexStack.push(i--);

			} else {

				/*
				 * Current stack top is not useful.
				 *
				 * Since its temperature is less than or equal
				 * to the current temperature, it can never be
				 * the next warmer day for any element further left.
				 */
				indexStack.pop();
			}
		}

		return nextHigh;
	}
}