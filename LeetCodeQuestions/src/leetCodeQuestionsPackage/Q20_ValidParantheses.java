package leetCodeQuestionsPackage;

import java.util.Stack;

/**
 * LeetCode Q20 - Valid Parentheses
 * ----------------------------------------
 * 📘 Overview:
 * Given a string containing just the characters:
 *
 * ()
 * {}
 * []
 *
 * determine whether the input string is valid.
 *
 * A string is considered valid if:
 * 1. Every opening bracket has a corresponding closing bracket.
 * 2. Brackets are closed in the correct order.
 * 3. Every closing bracket matches the most recently opened bracket.
 *
 * 🧩 Examples:
 * Input  : "()"
 * Output : true
 *
 * Input  : "()[]{}"
 * Output : true
 *
 * Input  : "(]"
 * Output : false
 *
 * Input  : "([)]"
 * Output : false
 *
 * Input  : "{[]}"
 * Output : true
 *
 * ⚙️ Approach:
 * 1. Traverse the string character by character.
 * 2. Push every opening bracket onto a stack.
 * 3. For every closing bracket:
 *    - Determine the expected opening bracket.
 *    - Check whether the stack top contains it.
 * 4. If mismatch occurs, return false immediately.
 * 5. After processing all characters:
 *    - Stack must be empty for the string to be valid.
 *
 * 🧮 Complexity Analysis:
 * Time  : O(n)
 * Space : O(n)
 *
 * where n = length of the string.
 *
 * 🧠 Key Insights:
 * - Stack naturally models nested structures.
 * - The most recently opened bracket must be closed first.
 * - This is a classic Last-In-First-Out (LIFO) problem.
 *
 * 🔍 Related Topics:
 * Stack, Strings
 *
 * ----------------------------------------
 * Author: Nishant Anand
 * Repository: LeetCode
 
 * Example:
 *   s="([])" -> true; s="([)]" -> false.
 *
 * Complexity:
 *   O(n) time, O(n) worst-case stack space.
 *
 */
public class Q20_ValidParantheses {

	public static void main(String[] args) {

		String str = "[{}]";

		System.out.println(isValid(str));
	}

	/**
	 * Determines whether the given parentheses sequence is valid.
	 *
	 * Uses a stack to track opening brackets and verifies that
	 * every closing bracket matches the most recently opened bracket.
	 *
	 * @param s Input string containing bracket characters
	 * @return true if valid, otherwise false
	 */
	public static boolean isValid(String s) {

		// Stores unmatched opening brackets
		Stack<Character> stack = new Stack<>();

		for (char ch : s.toCharArray()) {

			char expectedCh;

			switch (ch) {

			// Opening brackets are pushed onto the stack
			case '[':
			case '{':
			case '(':
				stack.push(ch);
				continue;

			// Determine expected matching opening bracket
			case ')':
				expectedCh = '(';
				break;

			case '}':
				expectedCh = '{';
				break;

			case ']':
				expectedCh = '[';
				break;

			// Invalid character encountered
			default:
				return false;
			}

			/*
			 * A valid closing bracket requires:
			 * 1. Stack must not be empty.
			 * 2. Top element must match the expected opening bracket.
			 */
			if (stack.isEmpty() || stack.pop() != expectedCh) {
				return false;
			}
		}

		// All opening brackets must be matched and removed
		return stack.isEmpty();
	}
}