
package leetCodeQuestionsPackage;

/**
 * LeetCode Q1423 - Maximum Points You Can Obtain from Cards
 * ----------------------------------------
 *
 * Overview:
 * Given an integer array cardPoints, each element represents
 * the points associated with a card.
 *
 * In each step, we can pick one card from either the beginning
 * or the end of the array. We must pick exactly k cards.
 *
 * Return the maximum possible score obtained from these k cards.
 *
 * Example:
 * Input:
 *   cardPoints = [1, 2, 3, 4, 5, 6, 1]
 *   k = 3
 *
 * Output:
 *   12
 *
 * Explanation:
 *   Possible combinations of picking exactly 3 cards:
 *
 *   0 from left + 3 from right = 5 + 6 + 1 = 12
 *   1 from left + 2 from right = 1 + 6 + 1 = 8
 *   2 from left + 1 from right = 1 + 2 + 1 = 4
 *   3 from left + 0 from right = 1 + 2 + 3 = 6
 *
 *   Maximum Score = 12
 *
 * Approach:
 * Sliding Window - Circular Array
 *
 * There are two implementations:
 *
 * 1. maxScore() - Two-Loop Approach (Primary)
 *
 *    a. Start by selecting the last k elements as the initial
 *       window. Calculate their sum using getWindowSum().
 *
 *    b. Maintain two pointers:
 *       - left  = Index of the outgoing card from the right end.
 *       - right = Index of the incoming card from the left end.
 *
 *    c. Gradually replace cards from the right end with cards
 *       from the left end.
 *
 *    d. For every slide:
 *
 *       windowScore = windowScore
 *                   + cardPoints[right]
 *                   - cardPoints[left];
 *
 *    e. Use modulo to handle circular movement of pointers.
 *
 *    f. Update maxScore after every valid combination.
 *
 *    g. Stop when all k cards have been transferred from
 *       the right-end selection to the left-end selection.
 *
 *    The initial window requires O(k) time and the sliding
 *    process performs k constant-time updates.
 *
 * 2. maxScore_SingleLoop() - Single-Loop Approach (Alternative)
 *
 *    a. Treat the input array as circular.
 *
 *    b. Start with both pointers at index (len - k).
 *
 *    c. Build the initial k-element window within the same
 *       loop that subsequently processes sliding windows.
 *
 *    d. Calculate the circular distance between the pointers
 *       to track the current window size.
 *
 *    e. Whenever the window reaches size k + 1:
 *       - Remove the outgoing element.
 *       - Advance the left pointer.
 *
 *    f. Add the incoming element and update maxScore whenever
 *       the window size becomes k.
 *
 *    g. Continue until every valid combination is examined.
 *
 *    This avoids a separate initial-window loop but requires
 *    additional branching and circular-distance calculations.
 *
 * Important Observation:
 *   Having fewer loops does not necessarily make an algorithm
 *   faster.
 *
 *   Both approaches process O(k) elements and use O(1)
 *   additional space.
 *
 *   The two-loop approach is easier to understand, maintain,
 *   and verify because each slide has a simple invariant:
 *
 *   New Window Sum = Previous Window Sum
 *                  - Outgoing Card + Incoming Card
 *
 * Complexity:
 * Let:
 *   N = Number of cards.
 *   K = Number of cards to select.
 *
 * Time Complexity: O(K)
 *   - Initial window calculation takes O(K).
 *   - Sliding through the remaining combinations takes O(K).
 *   - Each window update requires O(1) time.
 *   - The single-loop version also performs O(K) iterations.
 *
 * Space Complexity: O(1)
 *   - Only a fixed number of variables and pointers are used.
 *   - No additional arrays or data structures are created.
 *
 * Edge Cases:
 *   - k == N: All cards must be selected.
 *   - k == 1: Select the maximum of the first and last cards.
 *   - All card values equal: Every combination has equal score.
 *
 * Note:
 *   LeetCode guarantees 1 <= k <= cardPoints.length.
 *   The existing Integer.MIN_VALUE return for k > length
 *   is retained from the original implementation.
 */

public class Q1423_MaximumPointsYouCanObtainFromCards {

	public static void main(String[] args) {

		int[] cardPoints = new int[] { 1, 2, 3, 4, 5, 6, 1 };
		int k = 3;

		// int[] cardPoints = new int[] { 2, 2, 2 };
		// int k = 2;

		// int[] cardPoints = new int[] { 9, 7, 7, 9, 7, 7, 9 };
		// int k = 7;

		System.out.println(maxScore(cardPoints, k));
	}

	/**
	 * Alternative Approach:
	 * Circular Sliding Window - Single Loop
	 */
	public static int maxScore_SingleLoop(int[] cardPoints, int k) {

		int maxScore = Integer.MIN_VALUE;

		int len = cardPoints.length;

		if (k > len) {
			return maxScore;
		}

		// Now k <= cardPoints.length

		int left = len - k;
		int windowScore = 0;
		int right = left;

		if (left == 0) {

			// Full array
			while (right < k) {
				windowScore += cardPoints[right++];
			}

			maxScore = windowScore;

		} else {

			while (left != 0 || right != k) {

				int distance = right < left // right has rotated
						? len - (left - right) + 1
						: right - left + 1;

				if (distance == k + 1) {

					windowScore -= cardPoints[left];
					left = (left + 1) % len;
					distance--;
				}

				windowScore += cardPoints[right];

				if (distance == k) {
					maxScore = Math.max(maxScore, windowScore);
				}

				right = (right + 1) % len;
			}
		}

		return maxScore;
	}

	/**
	 * Primary Approach:
	 * Sliding Window - Initial Window + Sliding Loop
	 */
	public static int maxScore(int[] cardPoints, int k) {

		int maxScore = Integer.MIN_VALUE;

		int len = cardPoints.length;

		if (k > len) {
			return maxScore;
		}

		// Now k <= cardPoints.length

		// Initial Window
		int left = len - k, right = len - 1;

		int windowScore = getWindowSum(cardPoints, left, right);

		maxScore = Math.max(maxScore, windowScore);
		if (left == 0) {
			return windowScore;
		}

		while (left != 0) {

			right = (right + 1) % len;

			windowScore = windowScore + cardPoints[right] - cardPoints[left];

			maxScore = Math.max(maxScore, windowScore);

			left = (left + 1) % len;
		}

		return maxScore;
	}

	private static int getWindowSum(int[] cardPoints, int left, int right) {

		int sum = 0;

		for (int i = left; i <= right; ++i) {
			sum += cardPoints[i];
		}

		return sum;
	}
}
