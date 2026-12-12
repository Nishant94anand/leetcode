package leetCodeQuestionsPackage;

import java.util.Arrays;

/**
 * LeetCode Q853 - Car Fleet
 * ----------------------------------------
 * 📘 Overview:
 * There are n cars traveling towards a destination (target).
 *
 * Each car has:
 * - A starting position
 * - A constant speed
 *
 * A faster car cannot pass a slower car ahead of it.
 * If it catches up, both cars become part of the same fleet and
 * travel together at the slower fleet speed.
 *
 * Return the number of car fleets that will arrive at the target.
 *
 * 🧩 Examples:
 * Input:
 * target = 12
 * position = [10,8,0,5,3]
 * speed    = [2,4,1,1,3]
 *
 * Output:
 * 3
 *
 * ⚙️ Approach:
 * 1. Calculate time required for every car to reach the target.
 *
 *    time = (target - position) / speed
 *
 * 2. Sort cars by position in descending order.
 *    (closest car to the target first)
 *
 * 3. Traverse from front to back:
 *
 *    - If a car requires more time than every fleet seen so far,
 *      it cannot catch the fleet ahead and forms a new fleet.
 *
 *    - Otherwise, it catches the fleet ahead and merges into it.
 *
 * 4. Count the number of fleets formed.
 *
 * 🧮 Complexity Analysis:
 * Time  : O(n log n)
 * Space : O(n)
 *
 * 🧠 Key Insights:
 * - Actual movement simulation is unnecessary.
 * - Arrival time alone determines fleet formation.
 * - Processing cars from nearest to target avoids complicated
 *   catch-up calculations.
 * - A fleet's arrival time is determined by the slowest car
 *   within that fleet.
 *
 * 🔍 Related Topics:
 * Arrays, Sorting, Monotonic Stack
 *
 * ----------------------------------------
 * Author: Nishant Anand
 * Repository: LeetCode
 
 * Example:
 *   target=12, positions=[10,8,0,5,3], speeds=[2,4,1,1,3] -> 3.
 *
 * Complexity:
 *   O(n log n) time for sorting, O(n) auxiliary space.
 *
 */
public class Q853_CarFleet {

	public static void main(String[] args) {

		int target = 10;

		int[] position = new int[] { 6, 8 };
		int[] speed = new int[] { 3, 2 };

		int carFleet = carFleet(target, position, speed);

		System.out.println("Car Fleets: " + carFleet);
	}

	/**
	 * Returns the number of fleets that reach the target.
	 *
	 * Uses arrival-time analysis instead of simulating car movement.
	 *
	 * @param target Destination point
	 * @param position Starting positions of cars
	 * @param speed Speeds of cars
	 * @return Number of fleets reaching the destination
	 */
	public static int carFleet(int target, int[] position, int[] speed) {

		// Arrival times ordered by descending positions
		double[] timeOfArrivals =
				getArrivalTimesSortedByDescendingPositions(
						target,
						position,
						speed);

		int carFleets = 0;

		/*
		 * Stores the arrival time of the latest fleet encountered.
		 *
		 * Any car with a smaller or equal arrival time will catch
		 * that fleet and merge into it.
		 */
		double highestArrivalTime = -1;

		for (double arrivalTime : timeOfArrivals) {

			/*
			 * A larger arrival time means this car cannot catch
			 * the fleet ahead and therefore forms a new fleet.
			 */
			if (arrivalTime > highestArrivalTime) {

				highestArrivalTime = arrivalTime;

				carFleets++;
			}
		}

		return carFleets;
	}

	/**
	 * Computes arrival times of all cars and returns them ordered
	 * by descending positions.
	 *
	 * Example:
	 *
	 * Position : [10, 8, 5]
	 * Speed    : [ 2, 4, 1]
	 *
	 * Arrival:
	 * [1.0, 1.0, 7.0]
	 *
	 * @param target Destination point
	 * @param positions Starting positions
	 * @param speeds Car speeds
	 * @return Arrival times sorted by descending positions
	 */
	private static double[] getArrivalTimesSortedByDescendingPositions(
			int target,
			int[] positions,
			int[] speeds) {

		int numberOfCars = positions.length;

		/*
		 * Column 0 -> Position
		 * Column 1 -> Arrival Time
		 */
		double[][] positionAndTime =
				new double[numberOfCars][2];

		for (int i = 0; i < numberOfCars; ++i) {

			int position = positions[i];
			int speed = speeds[i];

			// Time required to reach the destination
			double time =
					(double) (target - position) / speed;

			positionAndTime[i][0] = position;
			positionAndTime[i][1] = time;
		}

		// Process cars nearest to target first
		Arrays.sort(
				positionAndTime,
				(a, b) -> Double.compare(b[0], a[0]));

		double[] timeOfArrivals = new double[numberOfCars];

		for (int i = 0; i < numberOfCars; ++i) {

			/*
			 * Position is no longer needed after sorting.
			 * Only arrival times are required for fleet counting.
			 */
			timeOfArrivals[i] = positionAndTime[i][1];
		}

		return timeOfArrivals;
	}
}