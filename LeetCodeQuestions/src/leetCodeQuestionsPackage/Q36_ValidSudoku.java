package leetCodeQuestionsPackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode Q36 - Valid Sudoku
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
 * Note:
 * - Empty cells are represented by '.'
 * - We only need to validate the current board.
 * - We are NOT required to solve the Sudoku.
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
 * Instead of repeatedly scanning rows, columns and boxes,
 * we maintain three separate structures:
 *
 *      rows
 *      columns
 *      boxes
 *
 * Each structure stores digits already encountered.
 *
 * While traversing the board:
 *
 *      Insert digit into row
 *      Insert digit into column
 *      Insert digit into box
 *
 * If insertion fails anywhere,
 * a duplicate has been found.
 *
 * Return false immediately.
 *
 * 🧮 Complexity Analysis:
 *
 * Time  : O(81) -> O(1)
 * Space : O(81) -> O(1)
 *
 * Since Sudoku board size is fixed (9x9),
 * both time and space are effectively constant.
 *
 * 🧠 Key Insights:
 *
 * - Validation happens during insertion.
 * - No second traversal is required.
 * - Rows, columns and boxes are treated independently.
 * - HashSet.add() conveniently detects duplicates.
 *
 * 🔍 Related Topics:
 * HashSet, HashMap, Matrix, Simulation
 *
 * ----------------------------------------
 * Author: Nishant Anand
 * Repository: LeetCode
 
 * Complexity:
 *   O(81) time; O(81) bounded auxiliary space for a fixed 9x9 board.
 *
 */
public class Q36_ValidSudoku {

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
	 * Validates the entire Sudoku board.
	 *
	 * Creates a SudokuBoard object that maintains validation state.
	 *
	 * Every cell is inserted one-by-one.
	 * If any insertion violates Sudoku rules,
	 * validation stops immediately.
	 *
	 * @param board Sudoku board
	 * @return true if valid, false otherwise
	 */
	public static boolean isValidSudoku(char[][] board) {

		SudokuBoard sudokuBoard = new SudokuBoard();

		for (int row = 0; row < board.length; ++row) {

			for (int col = 0; col < board[row].length; ++col) {

				boolean isValid =
						sudokuBoard.insert(board[row][col], row, col);

				if (!isValid) {
					return false;
				}
			}
		}

		return true;
	}
}

/**
 * Maintains Sudoku validation state.
 *
 * Conceptually:
 *
 * rows:
 *      Row Number -> Digits already present
 *
 * cols:
 *      Column Number -> Digits already present
 *
 * boxes:
 *      Box Number -> Digits already present
 *
 * Example:
 *
 * rows.get(0)
 *
 * may contain:
 *
 *      [5,3,7]
 *
 * meaning row 0 already contains those digits.
 *
 * This class performs validation incrementally
 * while values are being inserted.
 */
class SudokuBoard {

	/**
	 * Row Number -> Digits already present.
	 */
	private Map<Integer, Set<Character>> rows;

	/**
	 * Column Number -> Digits already present.
	 */
	private Map<Integer, Set<Character>> cols;

	/**
	 * Box Number -> Digits already present.
	 */
	private Map<Integer, Set<Character>> boxes;

	/**
	 * Representation of an empty cell.
	 */
	private static final char EMPTY = '.';

	public SudokuBoard() {

		rows = new HashMap<>();
		cols = new HashMap<>();
		boxes = new HashMap<>();
	}

	/**
	 * Attempts to insert a value into the Sudoku.
	 *
	 * Validation occurs simultaneously for:
	 *
	 *      Row
	 *      Column
	 *      Box
	 *
	 * If any insertion fails,
	 * Sudoku rules have been violated.
	 *
	 * @param ch Digit to insert
	 * @param row Row index
	 * @param col Column index
	 * @return true if valid insertion, false otherwise
	 */
	public boolean insert(Character ch, Integer row, Integer col) {

		/*
		 * Empty cells are ignored.
		 *
		 * Also protects against invalid coordinates.
		 */
		if (ch == EMPTY
				|| row > 8 || row < 0
				|| col > 8 || col < 0) {
			return true;
		}

		/*
		 * All three insertions must succeed.
		 *
		 * HashSet.add() returns:
		 *
		 * true  -> element inserted
		 * false -> duplicate found
		 */
		return insertInRow(row, ch)
				&& insertInCol(col, ch)
				&& insertInBox(row, col, ch);
	}

	/**
	 * Inserts a digit into its corresponding 3x3 box.
	 *
	 * Example:
	 *
	 * Cell (0,0) belongs to Box 0
	 * Cell (1,2) belongs to Box 0
	 * Cell (4,4) belongs to Box 4
	 * Cell (8,8) belongs to Box 8
	 *
	 * @param row Row index
	 * @param col Column index
	 * @param ch Digit
	 * @return true if insertion successful
	 */
	private boolean insertInBox(
			Integer row,
			Integer col,
			Character ch) {

		Integer box = getBox(row, col);

		if (!boxes.containsKey(box)) {
			boxes.put(box, new HashSet<>());
		}

		return boxes.get(box).add(ch);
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
	 * Example:
	 *
	 * Cell (0,0)
	 *
	 *      colComponent = 0 / 3 = 0
	 *      rowComponent = 0 - (0 % 3) = 0
	 *
	 *      box = 0 + 0 = 0
	 *
	 * Cell (4,5)
	 *
	 *      colComponent = 5 / 3 = 1
	 *      rowComponent = 4 - (4 % 3) = 3
	 *
	 *      box = 3 + 1 = 4
	 *
	 * Cell (8,8)
	 *
	 *      colComponent = 8 / 3 = 2
	 *      rowComponent = 8 - (8 % 3) = 6
	 *
	 *      box = 6 + 2 = 8
	 *
	 * @param row Row index
	 * @param col Column index
	 * @return Box number (0-8)
	 */
	private Integer getBox(Integer row, Integer col) {

		Integer colComponent = col / 3;

		/*
		 * Produces:
		 *
		 * Rows 0,1,2 -> 0
		 * Rows 3,4,5 -> 3
		 * Rows 6,7,8 -> 6
		 */
		Integer rowComponent = row - (row % 3);

		Integer box = rowComponent + colComponent;

		return box;
	}

	/**
	 * Inserts a digit into a column.
	 *
	 * @param col Column index
	 * @param ch Digit
	 * @return true if insertion successful
	 */
	private boolean insertInCol(Integer col, Character ch) {

		if (!cols.containsKey(col)) {
			cols.put(col, new HashSet<Character>());
		}

		return cols.get(col).add(ch);
	}

	/**
	 * Inserts a digit into a row.
	 *
	 * @param row Row index
	 * @param ch Digit
	 * @return true if insertion successful
	 */
	private boolean insertInRow(Integer row, Character ch) {

		if (!rows.containsKey(row)) {
			rows.put(row, new HashSet<Character>());
		}

		return rows.get(row).add(ch);
	}
}

