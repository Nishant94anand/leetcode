package leetCodeQuestionsPackage;

/**
 *
 * LeetCode Q875 - Koko Eating Bananas
 *
 * 📘 Problem:
 *
 * Koko has several piles of bananas and has H hours to eat all of them.
 *
 * Koko can choose an integer eating speed K. During every hour, she chooses
 * one pile and eats up to K bananas from that pile. If the pile contains fewer
 * than K bananas, she finishes that pile during that hour.
 *
 * The goal is to find the minimum integer eating speed K that allows Koko to
 * finish all banana piles within H hours.
 *
 * 🧩 Example:
 *
 * Input:
 *
 * piles = [3, 6, 7, 11]
 * h = 8
 *
 * Possible speeds:
 *
 * K = 4
 *
 * 3 → 1 hour
 * 6 → 2 hours
 * 7 → 2 hours
 * 11 → 3 hours
 *
 * Total = 8 hours
 *
 * Therefore:
 *
 * Minimum Eating Speed = 4
 *
 * ⚙️ Approach:
 *
 * This problem can be solved using Binary Search on the answer.
 *
 * The answer is the eating speed K, so instead of searching through the piles,
 * search through the possible values of K.
 *
 * The possible speed range is:
 *
 * Minimum Speed = 1
 * Maximum Speed = maximum pile size
 *
 * Why is maximum pile size a valid upper bound?
 *
 * If K equals the largest pile size, every pile can be finished in at most one
 * hour. Therefore, this is always a feasible upper bound.
 *
 * For every candidate speed:
 *
 * 1. Calculate how many hours are required to finish all piles.
 * 2. If required hours > H, the speed is too slow.
 * 3. If required hours <= H, the speed is acceptable, but a smaller speed may
 *    also work.
 *
 * Since increasing K can only decrease or maintain the required time, the
 * problem has the monotonic property required for Binary Search.
 *
 * 🧩 Binary Search Logic:
 *
 * If:
 *
 * timeRequired > H
 *
 * Then:
 *
 * speed is too slow → search RIGHT
 *
 * Otherwise:
 *
 * timeRequired <= H
 *
 * speed is acceptable → save it and search LEFT for a smaller valid speed.
 *
 * 🧮 Time Required for One Pile:
 *
 * For a pile containing P bananas and eating speed K:
 *
 * hours = ceil(P / K)
 *
 * This is implemented using integer division and remainder:
 *
 * P / K + 1, when P is not exactly divisible by K.
 *
 * 🧠 Why Binary Search Works:
 *
 * The required eating time is monotonically decreasing as the eating speed
 * increases.
 *
 * Example:
 *
 * Speed:          2    3    4    5    6
 * Required Time:  10   7    6    5    5
 *
 * Once a speed becomes acceptable, every larger speed will also be acceptable.
 *
 * Therefore, Binary Search can efficiently find the first acceptable speed.
 *
 * 🧮 Complexity Analysis:
 *
 * Let:
 *
 * N = number of banana piles
 * M = maximum number of bananas in a pile
 *
 * Time : O(N log M)
 *
 * Binary Search performs O(log M) iterations and every iteration scans all N
 * piles to calculate the required eating time.
 *
 * Space : O(1)
 *
 * Only a constant number of variables are used apart from the input.
 *
 * 🧠 Key Insights:
 *
 * - This is a Binary Search on Answer problem.
 * - The search space is the possible eating speed, not the input array.
 * - 1 is the minimum possible eating speed.
 * - Maximum pile size is a guaranteed feasible upper bound.
 * - If a speed takes more than H hours, all smaller speeds are also invalid.
 * - If a speed finishes within H hours, larger speeds are also valid.
 * - The first acceptable speed found by Binary Search is the minimum speed.
 * - long is used for total required time to avoid integer overflow.
 *
 * 🔍 Related Topics:
 *
 * Binary Search, Binary Search on Answer, Search Space, Monotonic Functions,
 * Arrays
 *
 * Author: Nishant Anand
 * Repository: Java Learning
 
 * Overview:
 *   Find minimum integer eating speed that finishes given banana piles within h hours.
 *
 * Complexity:
 *   O(n log M) time and O(1) auxiliary space, where M is the largest pile.
 *
 */
public class Q875_KokoEatingBananas {

	/**
	 * Demonstrates the Koko Eating Bananas solution.
	 *
	 * Different test cases are kept in comments for quick experimentation.
	 *
	 * @param args Command-line arguments
	 */
	public static void main(String[] args) {

		//		int[] piles = new int[] {
		//				159061844, 517725047, 376711793, 557608450,
		//				386051217, 915761849, 443805917, 541997964,
		//				420003629
		//		};
		//		int h = 771473915;

		//		int[] piles = new int[] {
		//				980628391, 681530205, 734313996, 168632541
		//		};
		//		int h = 819870953;

		int[] piles = new int[] { 805306368, 805306368, 805306368 };

		int h = 1000000000;

		/*
		 * Find the minimum eating speed that allows Koko to finish all piles
		 * within the given number of hours.
		 */
		int eatingSpeed = minEatingSpeed(piles, h);

		System.out.println("Min Eating Speed: " + eatingSpeed);
	}

	/**
	 * Finds the minimum eating speed required to finish all banana piles within
	 * the given number of hours.
	 *
	 * Binary Search is performed over the possible eating speeds.
	 *
	 * @param piles Array containing the number of bananas in each pile
	 * @param h Maximum number of hours available
	 *
	 * @return Minimum integer eating speed that allows all bananas to be eaten
	 *         within h hours
	 */
	public static int minEatingSpeed(int[] piles, int h) {

		int max = -1;

		/*
		 * The maximum pile size is used as the upper bound of the search space.
		 *
		 * At this speed, even the largest pile can be consumed in one hour,
		 * making this a guaranteed feasible upper bound.
		 */
		for (int i = 0; i < piles.length; ++i) {

			int count = piles[i];

			if (count > max) {
				max = count;
			}
		}

		/*
		 * The minimum possible eating speed is 1 banana per hour.
		 *
		 * A tighter mathematical lower bound could be calculated using:
		 *
		 * ceil(sum of all bananas / h)
		 *
		 * but that requires an additional pass and is not necessary because the
		 * binary search already reduces the search space to O(log M).
		 */
		int min = 1;

		return calculateMinimumEatingSpeed(piles, h, min, max);
	}

	/**
	 * Performs Binary Search over the possible eating speeds.
	 *
	 * For every candidate speed, the total number of hours required is
	 * calculated.
	 *
	 * If the candidate takes too long, search the higher half. Otherwise, save
	 * the candidate as a valid answer and search the lower half.
	 *
	 * @param piles Array containing the number of bananas in each pile
	 * @param h Maximum number of hours available
	 * @param min Minimum possible eating speed
	 * @param max Maximum possible eating speed
	 *
	 * @return Minimum acceptable eating speed
	 */
	private static int calculateMinimumEatingSpeed(int[] piles, int h, int min, int max) {

		int left = min;
		int right = max;

		/*
		 * Maximum pile size is guaranteed to be a feasible speed, so initialize
		 * the answer with max.
		 */
		int minAcceptableSpeed = max;

		while (left <= right) {

			/*
			 * Calculate the middle speed.
			 *
			 * Using left + (right - left) / 2 avoids potential overflow in the
			 * expression left + right.
			 */
			int speed = left + (right - left) / 2;

			/*
			 * Calculate how many hours are required at this candidate speed.
			 *
			 * long is used because the total number of hours can exceed the
			 * integer range for large inputs.
			 */
			long timeRequired = calculateTimeRequiredForSpeed(piles, speed);

			if (timeRequired > h) {

				/*
				 * This speed is too slow.
				 *
				 * Any smaller speed will require at least as much time, so search
				 * the higher half of the search space.
				 */
				left = speed + 1;

			} else {

				/*
				 * This speed is acceptable.
				 *
				 * Try smaller speeds to determine whether an even smaller
				 * acceptable speed exists.
				 */
				right = speed - 1;

				minAcceptableSpeed = speed;
			}
		}

		return minAcceptableSpeed;
	}

	/**
	 * Calculates the total number of hours required to eat all banana piles at a
	 * given eating speed.
	 *
	 * For a pile containing P bananas and speed K:
	 *
	 *     hours = ceil(P / K)
	 *
	 * Integer division and remainder are used to calculate the ceiling value.
	 *
	 * @param piles Array containing the number of bananas in each pile
	 * @param speed Candidate eating speed
	 *
	 * @return Total number of hours required at the given speed
	 */
	private static long calculateTimeRequiredForSpeed(int[] piles, int speed) {

		long time = 0;

		for (int i = 0; i < piles.length; ++i) {

			int count = piles[i];

			/*
			 * Calculate the complete hours required for this pile.
			 */
			int timeReq = count / speed;

			/*
			 * If some bananas remain after complete groups of 'speed', one
			 * additional hour is required.
			 */
			if (count % speed > 0) {
				timeReq++;
			}

			time += timeReq;
		}

		return time;
	}
}