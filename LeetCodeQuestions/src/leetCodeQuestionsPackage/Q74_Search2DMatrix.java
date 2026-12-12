package leetCodeQuestionsPackage;

/**
 *
 * LeetCode Q74 - Search a 2D Matrix
 *
 * 📘 Problem Statement:
 *
 * You are given an m x n integer matrix with the following properties:
 *
 * - Integers in each row are sorted from left to right.
 * - The first integer of each row is greater than the last integer of the
 *   previous row.
 *
 * Given an integer target, return true if target exists in the matrix.
 * Otherwise, return false.
 *
 * The solution should run in O(log(m * n)) time.
 *
 * 🧩 Example:
 *
 * Input:
 *
 * matrix =
 *
 * [
 *   [1,  3,  5,  7],
 *   [10, 11, 16, 20],
 *   [23, 30, 34, 60]
 * ]
 *
 * target = 11
 *
 * Output:
 *
 * true
 *
 * Explanation:
 *
 * 11 exists at:
 *
 * Row    = 1
 * Column = 1
 *
 * 🧩 Example 2:
 *
 * Input:
 *
 * matrix =
 *
 * [
 *   [1, 3]
 * ]
 *
 * target = 3
 *
 * Output:
 *
 * true
 *
 * ⚙️ Approach:
 *
 * Perform Binary Search twice.
 *
 * Step 1 - Search Suitable Row:
 *
 * For every row, we know:
 *
 * First Element <= all elements in that row
 * Last Element  >= all elements in that row
 *
 * Therefore, a row can contain target only if:
 *
 * matrix[row][0] <= target <= matrix[row][lastColumn]
 *
 * Binary Search is used to find such a row.
 *
 * Step 2 - Search Target Inside the Row:
 *
 * Once a suitable row is identified, perform a normal Binary Search on that row.
 *
 * 🧩 Dry Run:
 *
 * Matrix:
 *
 * [
 *   [1,  3,  5,  7],
 *   [10, 11, 16, 20],
 *   [23, 30, 34, 60]
 * ]
 *
 * Target = 11
 *
 * ─────────────────────────────────────────────────────────────
 *
 * Row Search:
 *
 * top = 0
 * bottom = 2
 *
 * Middle row = 1
 *
 * Row range:
 *
 * 10 ... 20
 *
 * Since:
 *
 * 10 <= 11 <= 20
 *
 * Row 1 can contain the target.
 *
 * ─────────────────────────────────────────────────────────────
 *
 * Column Search:
 *
 * Row 1:
 *
 * [10, 11, 16, 20]
 *
 * Binary Search:
 *
 * pivot = 1
 *
 * matrix[1][1] = 11
 *
 * Target found.
 *
 * Output = true
 *
 * 🧮 Complexity Analysis:
 *
 * Row Search:
 *
 * O(log M)
 *
 * Column Search:
 *
 * O(log N)
 *
 * Total:
 *
 * O(log M + log N)
 *
 * Since:
 *
 * log M + log N = log(M * N)
 *
 * Overall Time:
 *
 * O(log(M * N))
 *
 * Space:
 *
 * O(1)
 *
 * Only a constant number of variables are used.
 *
 * 🧠 Key Insights:
 *
 * - The matrix behaves like a sorted collection of rows.
 * - The first and last elements of each row allow us to identify the only possible row containing the target.
 * - Once the row is identified, the problem becomes a standard Binary Search.
 * - The important observation is that every row occupies a distinct sorted range because the first element of each row is greater than the last
 *   element of the previous row.
 *
 * 🔍 Related Topics:
 *
 * Arrays, Matrix, Binary Search, Divide and Conquer
 *
 * Author: Nishant Anand
 * Repository: DSA Learning
 
 * Overview:
 *   Search a matrix whose sorted rows have disjoint increasing ranges.
 *
 * Complexity:
 *   O(log(m*n)) time and O(1) auxiliary space for binary-search implementation.
 *
 */
public class Q74_Search2DMatrix {

	/**
	 * Demonstrates searching for an element inside a sorted 2D matrix.
	 *
	 * @param args Command-line arguments
	 */
	public static void main(String[] args) {

		int[][] matrix = {
				{ 1, 3, 5, 7 },
				{ 10, 11, 16, 20 },
				{ 23, 30, 34, 60 }
		};

		int target = 11;

//		int[][] matrix = {
//				{1, 3}
//		};
//
//		int target = 3;

		boolean found = searchMatrix(matrix, target);

		System.out.println(found);
	}

	/**
	 * Searches for a target value in the sorted 2D matrix.
	 *
	 * The search is performed in two stages:
	 *
	 * 1. Binary Search to identify the row that may contain the target.
	 *
	 * 2. Binary Search inside the selected row.
	 *
	 * @param matrix Sorted 2D matrix
	 * @param target Value to search for
	 *
	 * @return true if target exists, otherwise false
	 */
	public static boolean searchMatrix(int[][] matrix, int target) {

		int ROWS = matrix.length - 1;

		int COLS = matrix[0].length - 1;

		/*
		 * --------------------------------------------------------------- 
		 * Step 1: Search for the suitable row.
		 * ---------------------------------------------------------------
		 *
		 * A row can contain target only if:
		 *
		 * First element <= target <= Last element
		 *
		 * Since rows are ordered, Binary Search can be used to find the only possible
		 * row.
		 */
		int top = 0;

		int bottom = ROWS;

		int selectedRow = -1;

		while (top <= bottom) {

			int row = top + (bottom - top) / 2;

			/*
			 * Target is smaller than the first element of this row.
			 *
			 * Since rows are sorted, target cannot exist in this row or in any row below
			 * it.
			 */
			if (matrix[row][0] > target) {

				bottom = row - 1;

				/*
				 * Target is greater than the last element of this row.
				 * Therefore target must be in a later row.
				 */
			} else if (matrix[row][COLS] < target) {

				top = row + 1;

			} else {

				/*
				 * Target lies within the range of this row.
				 *
				 * This is the only row that can contain the target.
				 */
				selectedRow = row;

				break;
			}
		}

		/*
		 * No row can contain the target.
		 */
		if (selectedRow == -1) {
			return false;
		}

		/*
		 * ---------------------------------------------------------------
		 * Step 2: Binary Search inside the selected row.
		 * ---------------------------------------------------------------
		 */
		int start = 0;

		int end = COLS;

		int selectedCol = -1;

		while (start <= end) {

			int pivot = start + (end - start) / 2;

			if (matrix[selectedRow][pivot] < target) {

				/*
				 * Current value is smaller than target.
				 *
				 * Search the right half.
				 */
				start = pivot + 1;

			} else if (matrix[selectedRow][pivot] > target) {

				/*
				 * Current value is greater than target.
				 *
				 * Search the left half.
				 */
				end = pivot - 1;

			} else {

				/*
				 * Target found.
				 */
				selectedCol = pivot;

				break;
			}
		}

		return selectedCol != -1;
	}
}