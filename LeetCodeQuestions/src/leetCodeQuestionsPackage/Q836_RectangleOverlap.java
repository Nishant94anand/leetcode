package leetCodeQuestionsPackage;

/**
 * LeetCode #836 - Rectangle Overlap
 * <p>
 * Given two axis-aligned rectangles, determine whether they overlap
 * with a positive area.
 * <p>
 * Each rectangle is represented as:
 * <pre>
 * [x1, y1, x2, y2]
 * </pre>
 * where:
 * <ul>
 *   <li>(x1, y1) is the bottom-left corner</li>
 *   <li>(x2, y2) is the top-right corner</li>
 * </ul>
 * <p>
 * Important:
 * Two rectangles that only touch at an edge or a corner do NOT
 * count as overlapping because their common area is zero.
 * <p>
 * Approach:
 * <ul>
 *   <li>Check whether rec2 is completely to the left of rec1.</li>
 *   <li>Check whether rec1 is completely to the right of rec2.</li>
 *   <li>Check whether rec1 is completely above rec2.</li>
 *   <li>Check whether rec2 is completely below rec1.</li>
 * </ul>
 * <p>
 * If any of these conditions is true, the rectangles are completely
 * separated and therefore do not overlap.
 * Otherwise, they must have a positive-area overlap.
 * <p>
 * Time Complexity: O(1)
 * <br>
 * Space Complexity: O(1)
 
 * LeetCode Q836 - Rectangle Overlap
 * ----------------------------------------
 *
 * Overview:
 *   Check whether two axis-aligned rectangles share positive-area overlap.
 *
 * Example:
 *   rec1=[0,0,2,2], rec2=[1,1,3,3] -> true.
 *
 */
public class Q836_RectangleOverlap {

	public static void main(String[] args) {

		// Example 1: Rectangles overlap.
		// int[] rec1 = new int[] {0, 0, 2, 2};
		// int[] rec2 = new int[] {1, 1, 3, 3};

		// Example 2: Rectangles only touch at an edge.
		// Since the common area is zero, the answer is false.
		// int[] rec1 = new int[] {0, 0, 1, 1};
		// int[] rec2 = new int[] {1, 0, 2, 1};

		int[] rec1 = new int[] { 0, 0, 2, 2 };
		int[] rec2 = new int[] { 1, 1, 3, 3 };

		boolean isOverlap = isRectangleOverlap(rec1, rec2);

		System.out.println(isOverlap);
	}

	/**
	 * Determines whether two rectangles overlap with a positive area.
	 *
	 * <p>
	 * Instead of directly calculating the overlapping area, we check
	 * the four possible ways in which the rectangles can be completely
	 * separated:
	 * </p>
	 *
	 * <pre>
	 * 1. rec2 is completely to the LEFT of rec1
	 * 2. rec1 is completely to the RIGHT of rec2
	 * 3. rec1 is completely ABOVE rec2
	 * 4. rec2 is completely BELOW rec1
	 * </pre>
	 *
	 * <p>
	 * The use of {@code <=} is important. For example, if
	 * {@code rec2X2 == rec1X1}, the two rectangles only touch at
	 * an edge and therefore have zero overlapping area.
	 * </p>
	 *
	 * @param rec1 first rectangle represented as [x1, y1, x2, y2]
	 * @param rec2 second rectangle represented as [x1, y1, x2, y2]
	 * @return {@code true} if the rectangles overlap with positive area;
	 *         {@code false} otherwise
	 */
	public static boolean isRectangleOverlap(int[] rec1, int[] rec2) {

		int rec1X1 = rec1[0];
		int rec1X2 = rec1[2];
		int rec1Y1 = rec1[1];
		int rec1Y2 = rec1[3];

		int rec2X1 = rec2[0];
		int rec2X2 = rec2[2];
		int rec2Y1 = rec2[1];
		int rec2Y2 = rec2[3];

		// ------------------------------------------------------------
		// Check whether the rectangles are completely separated
		// horizontally or vertically.
		// ------------------------------------------------------------

		// rec2 is completely to the LEFT of rec1.
		//
		// Example:
		// rec2: [----]
		//              [----]: rec1
		//
		// If rec2's right boundary is equal to rec1's left boundary,
		// they only touch and have zero overlapping area.
		if (rec2X2 <= rec1X1) {
			return false;
		}

		// rec1 is completely to the RIGHT of rec2.
		if (rec1X2 <= rec2X1) {
			return false;
		}

		// rec1 is completely ABOVE rec2.
		if (rec1Y1 >= rec2Y2) {
			return false;
		}

		// rec2 is completely BELOW rec1.
		if (rec2Y2 <= rec1Y1) {
			return false;
		}

		// None of the separation conditions are true,
		// therefore the rectangles must have a positive-area overlap.
		return true;
	}
}