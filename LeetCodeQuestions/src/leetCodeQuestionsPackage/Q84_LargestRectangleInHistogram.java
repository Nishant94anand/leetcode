package leetCodeQuestionsPackage;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 *
 * LeetCode Q84 - Largest Rectangle in Histogram
 *
 * 📘 Problem Statement:
 *
 * Given an array of integers representing the heights of histogram bars,
 * return the area of the largest rectangle that can be formed within
 * the histogram.
 *
 * Each bar has:
 *
 * Width = 1
 * Height = heights[i]
 *
 * 🧩 Example 1:
 *
 * Input:
 *
 * [2,1,5,6,2,3]
 *
 * Histogram:
 * 
 *       █
 *     █ █
 *     █ █
 *     █ █   █
 * █   █ █ █ █
 * █ █ █ █ █ █
 * ----------------
 * 2 1 5 6 2 3
 *
 * Largest Rectangle:
 *
 * Height = 5
 * Width  = 2
 *
 * Area = 5 × 2 = 10
 *
 * Output:
 *
 * 10
 *
 * 🧩 Example 2:
 *
 * Input:
 *
 * [2,1,2]
 *
 * Histogram:
 *
 * █   █
 * █ █ █
 * -----
 * 2 1 2
 *
 * Largest Rectangle:
 *
 * Height = 1
 * Width  = 3
 *
 * Area = 3
 *
 * Output:
 *
 * 3
 *
 * ⚙️ Approach:
 *
 * Use a Monotonic Increasing Stack.
 *
 * The stack stores indices of bars whose heights are in increasing order.
 *
 * For every bar:
 *
 * 1. If current height is greater than or equal to the height represented
 *    by the stack top, push its index.
 *
 * 2. Otherwise, repeatedly pop taller bars and calculate the maximum
 *    rectangle they can form.
 *
 * Why does this work?
 *
 * When a bar is popped:
 *
 * - Current index becomes the first smaller element on the right.
 * - New stack top becomes the first smaller element on the left.
 *
 * Therefore we can immediately determine the maximum width for which
 * that bar can act as the limiting height.
 *
 * 🧩 Key Width Formula:
 *
 * After popping:
 *
 * Left Boundary  = stack.peek()
 * Right Boundary = current index
 *
 * Width:
 *
 * rightBoundary - leftBoundary - 1
 *
 * Special Case:
 *
 * If stack becomes empty:
 *
 * Width = current index
 *
 * because the rectangle extends all the way to the beginning.
 *
 * 🧩 Dry Run:
 *
 * Input:
 *
 * [2,1,2]
 *
 * Stack:
 *
 * []
 *
 * Push index 0
 *
 * [0]
 *
 * Current height = 1
 *
 * 2 > 1
 *
 * Pop index 0
 *
 * Height = 2
 * Width  = 1
 * Area   = 2
 *
 * Push index 1
 *
 * [1]
 *
 * Push index 2
 *
 * [2,1]
 *
 * Sentinel height 0 encountered.
 *
 * Pop index 2:
 *
 * Height = 2
 * Width  = 1
 * Area   = 2
 *
 * Pop index 1:
 *
 * Height = 1
 * Width  = 3
 * Area   = 3
 *
 * Maximum Area = 3
 *
 * 🧮 Complexity Analysis:
 *
 * Time  : O(N)
 *
 * Each index is:
 * - Pushed once
 * - Popped at most once
 *
 * Space : O(N)
 *
 * Stack may contain all indices in the worst case.
 *
 * 🧠 Key Insights:
 *
 * - Classic Monotonic Stack problem.
 * - Stores indices instead of heights.
 * - Width can be computed directly from neighbouring smaller elements.
 * - Every bar's maximum rectangle is calculated exactly once.
 * - Sentinel height (0) flushes all remaining bars from the stack.
 *
 * 🔍 Related Topics:
 *
 * Stack, Monotonic Stack, Next Smaller Element,
 * Daily Temperatures, Stock Span, Histogram Problems
 *
 * Author: Nishant Anand
 * Repository: DSA Learning
 
 * Overview:
 *   Find the largest rectangular area spanning adjacent histogram bars.
 *
 * Example:
 *   heights=[2,1,5,6,2,3] -> 10.
 *
 * Complexity:
 *   O(n) time and O(n) auxiliary stack space.
 *
 */
public class Q84_LargestRectangleInHistogram {

	/**
	 * Demonstrates the Largest Rectangle in Histogram solution.
	 * @param args Command-line arguments
	 */
	public static void main(String[] args) {

//		int[] heights = new int[] { 2, 1, 5, 6, 2, 3 };

		int[] heights = new int[] { 2, 1, 2 };

		int largestArea = largestRectangleArea(heights);

		System.out.println("Largest Area: " + largestArea);
	}

	/**
	 * Computes the largest rectangle area in a histogram.
	 * Uses a monotonic increasing stack containing histogram indices.
	 * @param heights Histogram bar heights
	 * @return Maximum rectangle area
	 */
	public static int largestRectangleArea(int[] heights) {

		if (heights.length == 0) {
			return 0;
		}

		if (heights.length == 1) {
			return heights[0];
		}

		int len = heights.length;
		int index = 0;

		/*
		 * Stores indices whose heights are in increasing order.		 *
		 * Example:		 *
		 * Heights: [1,2,4,6]		 *
		 * Stack: [0,1,2,3]
		 */
		Deque<Integer> increasingHeightIndexStack = new ArrayDeque<>();
		int maxArea = 0;

		/*
		 * Traverse one position beyond the array.
		 * The extra iteration introduces a virtual bar of height 0 which forces all
		 * remaining bars to be processed.
		 */
		while (index <= len) {

			int currHeight = index == len ? 0 : heights[index];

			/*
			 * Current bar maintains increasing order.
			 *
			 * Push its index and continue.
			 */
			if (increasingHeightIndexStack.isEmpty() || heights[increasingHeightIndexStack.peek()] <= currHeight) {
				increasingHeightIndexStack.push(index++);
				continue;
			}

			/*
			 * Current height is smaller.			 *
			 * Therefore the bar at the stack top can no longer extend further to the right.			 *
			 * Process its maximum possible rectangle.
			 */
			int indexToProcess = increasingHeightIndexStack.pop();
			int height = heights[indexToProcess];

			/*
			 * Determine the maximum width available for this height.			 *
			 * Right Boundary: Current index			 *
			 * Left Boundary: New stack top after pop
			 */
			int width = increasingHeightIndexStack.isEmpty() ? index : index - increasingHeightIndexStack.peek() - 1;
			int area = width * height;
			if (area > maxArea) {
				maxArea = area;
			}
		}

		return maxArea;
	}
}