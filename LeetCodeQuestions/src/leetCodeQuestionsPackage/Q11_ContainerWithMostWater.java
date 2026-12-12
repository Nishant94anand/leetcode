package leetCodeQuestionsPackage;

/**
 * LeetCode Q11 - Container With Most Water
 * ----------------------------------------
 *
 * Overview:
 *   Find the maximum area between two vertical lines and the x-axis.
 *
 * Example:
 *   heights=[1,8,6,2,5,4,8,3,7] -> 49.
 *
 * Approach:
 *   Start with opposite-end pointers; area=min(height[left],height[right])*width. Discard shorter/equal walls that cannot beat the current width-height bound.
 *
 * Complexity:
 *   O(n) time and O(1) auxiliary space.
 *
 */

public class Q11_ContainerWithMostWater {

	public static void main(String[] args) {
		int[] height = new int[] { 1 };
		int totalWater = maxArea(height);
		System.out.println(totalWater);

	}

	public static int maxArea(int[] heights) {
		if (heights.length < 2) {
			return 0;
		}

		int maxArea = 0;

		int left = 0;
		int right = heights.length - 1;

		while (left < right) {
			int heightLeft = heights[left];
			int heightRight = heights[right];

			int height = Math.min(heightLeft, heightRight);
			int width = right - left;

			int area = height * width;

			maxArea = maxArea > area ? maxArea : area;

			// Goal is to maximise, so change the smaller one
			if (heightRight < heightLeft) {
				while (left < right && heights[right] <= heightRight) {
					right--;
				}
			} else {
				while (left < right && heights[left] <= heightLeft) {

					left++;
				}
			}
		}

		return maxArea;
	}

}
