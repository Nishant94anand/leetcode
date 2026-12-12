package leetCodeQuestionsPackage;

/**
 * LeetCode Q36 - Valid Sudoku (Bit Masking Approach)
 * ----------------------------------------
 * 📘 Overview:
 * Determine if a partially filled Sudoku board is valid.
 *
 * A Sudoku board is valid if:
 *
 * 1. No duplicate digit exists in any row.
 * 2. No duplicate digit exists in any column.
 * 3. No duplicate digit exists in any 3x3 sub-box.
 *
 * This implementation uses Bit Masking instead of HashSets.
 *
 * 🧩 Example:
 *
 * Input:
 *
 * 5 3 . | . 7 . | . . .
 * 6 . . | 1 9 5 | . . .
 * . 9 8 | . . . | . 6 .
 * ------+-------+------
 * 8 . . | . 6 . | . . 3
 * 4 . . | 8 . 3 | . . 1
 * 7 . . | . 2 . | . . 6
 * ------+-------+------
 * . 6 . | . . . | 2 8 .
 * . . . | 4 1 9 | . . 5
 * . . . | . 8 . | . 7 9
 *
 * Output:
 * true
 *
 * ⚙️ Approach:
 *
 * Instead of storing digits in HashSets,
 * we store them inside integer bit masks.
 *
 * Example:
 *
 * Digit 1 -> Bit Position 0
 * Digit 2 -> Bit Position 1
 * Digit 3 -> Bit Position 2
 * ...
 * Digit 9 -> Bit Position 8
 *
 * Example:
 *
 * Row contains:
 *
 *      3, 5, 7
 *
 * Bit representation:
 *
 *      Bit 2 = ON
 *      Bit 4 = ON
 *      Bit 6 = ON
 *
 * To check if a digit already exists:
 *
 *      mask & digitMask
 *
 * To insert a digit:
 *
 *      mask |= digitMask
 *
 * 🧮 Complexity Analysis:
 *
 * Time  : O(81) -> O(1)
 * Space : O(27) -> O(1)
 *
 * Since Sudoku size is fixed,
 * both are effectively constant.
 *
 * 🧠 Key Insights:
 *
 * - Bit masks behave like compact HashSets.
 * - Each bit represents presence/absence of a digit.
 * - Duplicate detection becomes a simple bitwise AND operation.
 * - Insertion becomes a bitwise OR operation.
 *
 * 🔍 Related Topics:
 * Bit Manipulation, Arrays, Matrix
 *
 * ----------------------------------------
 * Author: Nishant Anand
 * Repository: LeetCode
 
 * Complexity:
 *   O(81) time, O(1) auxiliary space for a fixed 9x9 board.
 *
 */
public class Q36_ValidSudoku_BitMask {

	/**
	 * Representation of an empty Sudoku cell.
	 */
	private static final char EMPTY = '.';

	public static void main(String[] args) {

		char[][] board = new char[][] {
				{ '5', '3', '.', '.', '7', '.', '.', '.', '.' },
				{ '6', '.', '.', '1', '9', '5', '.', '.', '.' },
				{ '.', '9', '8', '.', '.', '.', '.', '6', '.' },
				{ '8', '.', '.', '.', '6', '.', '.', '.', '3' },
				{ '4', '.', '.', '8', '.', '3', '.', '.', '1' },
				{ '7', '.', '.', '.', '2', '.', '.', '.', '6' },
				{ '.', '6', '.', '.', '.', '.', '2', '8', '.' },
				{ '.', '.', '.', '4', '1', '9', '.', '.', '5' },
				{ '.', '.', '.', '.', '8', '.', '.', '7', '9' }
		};

		boolean isValid = isValidSudoku(board);

		System.out.println("IsValid: " + isValid);
	}

	/**
	 * Validates the Sudoku board using bit masks.
	 *
	 * rows[i]  -> Digits present in row i
	 * cols[i]  -> Digits present in column i
	 * boxes[i] -> Digits present in box i
	 *
	 * @param board Sudoku board
	 * @return true if valid, false otherwise
	 */
	public static boolean isValidSudoku(char[][] board) {

		int[] rows = new int[9];
		int[] cols = new int[9];
		int[] boxes = new int[9];

		for (int row = 0; row < board.length; ++row) {

			for (int col = 0; col < board[row].length; ++col) {

				char ch = board[row][col];

				if (ch == EMPTY) {
					continue;
				}

				/*
				 * Convert:
				 *
				 * '1' -> 0
				 * '2' -> 1
				 * ...
				 * '9' -> 8
				 *
				 * These become bit positions.
				 */
				int num = ch - '1';

				/*
				 * Creates a mask with only one bit ON.
				 *
				 * Example:
				 *
				 * num = 4
				 *
				 * 1 << 4
				 *
				 * 00010000
				 */
				int mask = 1 << num;

				int box = getBox(row, col);

				// Duplicate detected.
				if (alreadyExists(rows, row, cols, col, boxes, box, mask)) {
					return false;
				}

				// Record digit presence.
				insert(rows, row, cols, col, boxes, box, mask);
			}
		}

		return true;
	}

	/**
	 * Marks a digit as present in:
	 *
	 * Row
	 * Column
	 * Box
	 *
	 * Uses bitwise OR to turn ON the corresponding bit.
	 */
	private static void insert(
			int[] rows,
			int row,
			int[] cols,
			int col,
			int[] boxes,
			int box,
			int mask) {

		rows[row] |= mask;
		cols[col] |= mask;
		boxes[box] |= mask;
	}

	/**
	 * Checks whether a digit already exists in:
	 *
	 * Row
	 * Column
	 * Box
	 *
	 * Bitwise AND determines whether the digit's bit
	 * is already turned ON.
	 */
	private static boolean alreadyExists(
			int[] rows,
			int row,
			int[] cols,
			int col,
			int[] boxes,
			int box,
			int mask) {

		return ((rows[row] & mask) != 0)
				|| ((cols[col] & mask) != 0)
				|| ((boxes[box] & mask) != 0);
	}

	/**
	 * Calculates the 3x3 box number.
	 *
	 * Sudoku boxes:
	 *
	 *      +-----+-----+-----+
	 *      |  0  |  1  |  2  |
	 *      +-----+-----+-----+
	 *      |  3  |  4  |  5  |
	 *      +-----+-----+-----+
	 *      |  6  |  7  |  8  |
	 *      +-----+-----+-----+
	 *
	 * Examples:
	 *
	 * (0,0) -> Box 0
	 * (4,4) -> Box 4
	 * (8,8) -> Box 8
	 *
	 * @param row Row index
	 * @param col Column index
	 * @return Box number
	 */
	private static int getBox(int row, int col) {

		int colComponent = col / 3;

		/*
		 * Produces:
		 *
		 * Rows 0,1,2 -> 0
		 * Rows 3,4,5 -> 3
		 * Rows 6,7,8 -> 6
		 */
		int rowComponent = row - (row % 3);

		return rowComponent + colComponent;
	}
}