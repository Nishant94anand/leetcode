package leetCodeQuestionsPackage;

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
