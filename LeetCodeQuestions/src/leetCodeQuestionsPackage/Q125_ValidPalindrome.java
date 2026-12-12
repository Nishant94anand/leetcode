package leetCodeQuestionsPackage;

import java.util.Scanner;

/**
 * LeetCode Q125 - Valid Palindrome
 * ----------------------------------------
 * 📘 Overview:
 * Given a string, determine whether it is a palindrome,
 * considering only alphanumeric characters and ignoring case.
 *
 * A palindrome reads the same forward and backward after
 * filtering out all non-alphanumeric characters.
 *
 * 🧩 Examples:
 * Input  : "A man, a plan, a canal: Panama"
 * Output : true
 *
 * Input  : "race a car"
 * Output : false
 *
 * Input  : " "
 * Output : true
 *
 * ⚙️ Approach:
 * 1. Use two pointers:
 *    - One starting from the beginning.
 *    - One starting from the end.
 * 2. Skip all non-alphanumeric characters from both sides.
 * 3. Compare characters in a case-insensitive manner.
 * 4. If a mismatch is found, return false.
 * 5. Continue until pointers cross.
 * 6. If no mismatch is found, return true.
 *
 * 🧮 Complexity Analysis:
 * Time  : O(n)
 * Space : O(1)
 *
 * 🧠 Key Insights:
 * - No additional string is created.
 * - Characters are compared lazily as pointers move.
 * - Character.toLowerCase() allows case-insensitive comparison.
 * - Two Pointer technique efficiently solves the problem in a
 *   single traversal.
 *
 * 🔍 Related Topics:
 * Two Pointers, Strings
 *
 * ----------------------------------------
 * Author: Nishant Anand
 * Repository: LeetCode
 
 * Example:
 *   s="A man, a plan, a canal: Panama" -> true.
 *
 * Complexity:
 *   O(n) time and O(1) auxiliary space.
 *
 */
public class Q125_ValidPalindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Read input string
		String s = sc.nextLine();

		System.out.println("IsPalindrome: " + isPalindrome(s));
	}

	/**
	 * Determines whether the given string is a valid palindrome.
	 *
	 * Rules:
	 * - Ignore all non-alphanumeric characters.
	 * - Ignore case differences.
	 *
	 * @param s Input string
	 * @return true if the string is a palindrome, otherwise false
	 */
	public static boolean isPalindrome(String s) {
		int len = s.length();

		// Single character strings are always palindromes
		if (len == 1) {
			return true;
		}

		int start = 0;
		int end = len - 1;

		// Compare characters from both ends
		while (start < end) {

			// Skip invalid characters from the left
			while (start < end && !isAlphaNumeric(s.charAt(start))) {
				start++;
			}

			// Skip invalid characters from the right
			while (start < end && !isAlphaNumeric(s.charAt(end))) {
				end--;
			}

			// Compare valid characters ignoring case
			if (Character.toLowerCase(s.charAt(start))
					!= Character.toLowerCase(s.charAt(end))) {
				return false;
			}

			// Move pointers inward
			start++;
			end--;
		}

		return true;
	}

	/**
	 * Checks whether the given character is alphanumeric.
	 *
	 * Note:
	 * Java provides Character.isLetterOrDigit(c), but this custom
	 * implementation is intentionally written for practice and to
	 * demonstrate character range checks.
	 *
	 * @param c Character to validate
	 * @return true if alphanumeric, otherwise false
	 */
	private static boolean isAlphaNumeric(char c) {
		return (c >= 'A' && c <= 'Z')
				|| (c >= 'a' && c <= 'z')
				|| (c >= '0' && c <= '9');
	}
}