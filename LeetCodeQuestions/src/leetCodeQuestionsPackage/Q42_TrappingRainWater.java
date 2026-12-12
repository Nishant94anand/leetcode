package leetCodeQuestionsPackage;

/**
 *
 * LeetCode Q42 - Trapping Rain Water
 *
 * 📘 Problem Statement:
 *
 * Given n non-negative integers representing the elevation map where the width
 * of each bar is 1, compute how much rain water can be trapped after raining.
 *
 * 🧩 Example:
 *
 * Input:
 *
 * [0,2,0,3,1,0,1,3,2,1]
 *
 * Elevation:
 *
 *              █
 *      █       █
 *      █ █     █ █
 *      █ █   █ █ █
 * █    █ █ █ █ █ █
 * -------------------
 * 0 2 0 3 1 0 1 3 2 1
 *
 * Water trapped:
 *
 *      █ ~
 *      █ █
 *      █ █ ~ ~
 *      █ █ ~ █
 * █    █ █ █ █ █
 * -------------------
 *
 * Total Water = 7
 *
 * ⚙️ Approach:
 *
 * Water trapped above a column depends only on:
 *
 *      Maximum height on its left
 *      Maximum height on its right
 *
 * Water Level:
 *
 *      min(maxLeft, maxRight)
 *
 * Water trapped at current column:
 *
 *      min(maxLeft, maxRight) - currentHeight
 *
 * If this value becomes negative, no water can be trapped.
 *
 * Therefore:
 *
 *      max(
 *          min(maxLeft, maxRight) - currentHeight,
 *          0
 *      )
 *
 * Algorithm:
 *
 * 1. Build Left Max Array.
 *
 * 2. Build Right Max Array.
 *
 * 3. Iterate through every column.
 *
 * 4. Compute trapped water for each column.
 *
 * 5. Sum the result.
 *
 * 🧩 Dry Run:
 *
 * Heights:
 *
 * [0,2,0,3,1,0,1,3,2,1]
 *
 * Left Max:
 *
 * [0,0,2,2,3,3,3,3,3,3]
 *
 * Right Max:
 *
 * [3,3,3,3,3,3,3,2,1,0]
 *
 * Consider index 5:
 *
 * Height = 0
 *
 * Left Max = 3
 *
 * Right Max = 3
 *
 * Water =
 *
 * min(3,3) - 0
 *
 * = 3
 *
 * Consider index 4:
 *
 * Height = 1
 *
 * Left Max = 3
 *
 * Right Max = 3
 *
 * Water =
 *
 * 3 - 1
 *
 * = 2
 *
 * Continue similarly for every column.
 *
 * 🧮 Complexity Analysis:
 *
 * Left Max Construction  : O(N)
 *
 * Right Max Construction : O(N)
 *
 * Water Calculation      : O(N)
 *
 * Total Time : O(N)
 *
 * Extra Space:
 *
 * O(N)
 *
 * for the auxiliary left and right maximum arrays.
 *
 * 🧠 Key Insights:
 *
 * - Water can only be trapped when there are taller bars on BOTH sides.
 * - The smaller boundary determines the water level.
 * - Water above each column is completely independent once left and right
 *   maximum heights are known.
 * - Separating the solution into helper methods greatly improves readability
 *   and mirrors the natural thought process.
 *
 * 🔍 Related Topics:
 *
 * Arrays, Prefix Maximum, Suffix Maximum,
 * Two Pointers (Space Optimized Version)
 *
 * Author: Nishant Anand
 * Repository: Leetcode
 
 * Overview:
 *   Find total water retained between elevation bars after rain.
 *
 * Complexity:
 *   O(n) time for linear strategies; auxiliary space follows the specific implementation.
 *
 */
public class Q42_TrappingRainWater {

	/**
	 * Demonstrates the Trapping Rain Water solution.
	 *
	 * @param args Command-line arguments
	 */
	public static void main(String[] args) {

//		int[] heights = new int[] { 0, 2, 0, 3, 1, 0, 1, 3, 2, 1 };
//		int[] heights = new int[] { 0 };
//		int[] heights = new int[] { 1, 2 };
//		int[] heights = new int[] { 1, 2, 3 };

		int[] heights = new int[] { 3, 3, 3 };

		int totalWater = trap(heights);

		System.out.println(totalWater);
	}

	/**
	 * Computes the total rain water trapped.
	 *
	 * Strategy:
	 *
	 * 1. Construct Left Maximum Array.
	 *
	 * 2. Construct Right Maximum Array.
	 *
	 * 3. Calculate trapped water for every column.
	 *
	 * @param heights Elevation map
	 *
	 * @return Total units of trapped rain water
	 */
	public static int trap(int[] heights) {

		/*
		 * At least three bars are required to trap water.
		 */
		if (heights.length < 3) {
			return 0;
		}

		int[] maxInLeft = buildLeftMaxArray(heights);

		int[] maxInRight = buildRightMaxArray(heights);

		return getTotalWaterTrapped(heights, maxInLeft, maxInRight);
	}

	/**
	 * Computes the total trapped water by summing the contribution of every
	 * individual column.
	 *
	 * @param heights Original elevation map
	 * @param maxInLeft Prefix maximum array
	 * @param maxInRight Suffix maximum array
	 *
	 * @return Total trapped water
	 */
	private static int getTotalWaterTrapped(int[] heights, int[] maxInLeft, int[] maxInRight) {

		int totalWater = 0;

		for (int i = 0; i < heights.length; ++i) {

			int currentHeight = heights[i];

			int maxLeftHeight = maxInLeft[i];

			int maxRightHeight = maxInRight[i];

			totalWater += getTrappedWaterForColumn(currentHeight, maxLeftHeight, maxRightHeight);
		}

		return totalWater;
	}

	/**
	 * Computes the water trapped above a single column.
	 *
	 * Water Level:
	 *
	 * min(maxLeftHeight, maxRightHeight)
	 *
	 * Water Trapped:
	 *
	 * Water Level - Current Height
	 *
	 * Negative values indicate that no water can be trapped.
	 *
	 * @param currentHeight Height of the current column
	 * @param maxLeftHeight Maximum height on the left
	 * @param maxRightHeight Maximum height on the right
	 *
	 * @return Water trapped above the current column
	 */
	private static int getTrappedWaterForColumn(int currentHeight, int maxLeftHeight, int maxRightHeight) {

		return Math.max(Math.min(maxLeftHeight, maxRightHeight) - currentHeight, 0);
	}

	/**
	 * Builds an array containing the maximum height strictly to the right of
	 * every index.
	 *
	 * Example:
	 *
	 * Heights:
	 *
	 * [0,2,0,3,1]
	 *
	 * Right Max:
	 *
	 * [3,3,3,1,0]
	 *
	 * @param heights Elevation map
	 *
	 * @return Right Maximum Array
	 */
	private static int[] buildRightMaxArray(int[] heights) {

		int[] maxInRight = new int[heights.length];

		/*
		 * Last element has no bars on its right.
		 *
		 * Default value remains zero.
		 */
		for (int i = heights.length - 2; i >= 0; --i) {

			maxInRight[i] = Math.max(maxInRight[i + 1], heights[i + 1]);
		}

		return maxInRight;
	}

	/**
	 * Builds an array containing the maximum height strictly to the left of every
	 * index.
	 *
	 * Example:
	 *
	 * Heights:
	 *
	 * [0,2,0,3,1]
	 *
	 * Left Max:
	 *
	 * [0,0,2,2,3]
	 *
	 * @param heights Elevation map
	 *
	 * @return Left Maximum Array
	 */
	private static int[] buildLeftMaxArray(int[] heights) {

		int[] maxInLeft = new int[heights.length];

		/*
		 * First element has no bars on its left.
		 *
		 * Default value remains zero.
		 */
		for (int i = 1; i < heights.length; ++i) {

			maxInLeft[i] = Math.max(maxInLeft[i - 1], heights[i - 1]);
		}

		return maxInLeft;
	}
}