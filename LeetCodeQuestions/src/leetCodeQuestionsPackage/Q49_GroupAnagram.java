
package leetCodeQuestionsPackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode Q49 - Group Anagrams
 * ----------------------------------------
 *
 * Overview:
 * Given an array of strings, group all anagrams together.
 *
 * Two strings are anagrams if they contain the same characters
 * with exactly the same frequencies, regardless of their order.
 *
 * The order of the groups and the strings within each group
 * does not matter.
 *
 * Example:
 * Input:
 *   strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
 *
 * Output:
 *   [["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]
 *
 * Explanation:
 *   "eat", "tea", "ate" -> Same character frequencies.
 *   "tan", "nat"        -> Same character frequencies.
 *   "bat"               -> No other matching anagram.
 *
 * Approach:
 * HashMap + Character Frequency Array
 *
 * 1. Create a HashMap<String, List<String>> where:
 *    - Key   = Encoded character frequency signature.
 *    - Value = List of strings having that signature.
 *
 * 2. For each string:
 *    - Create a frequency array of size 26.
 *    - Count occurrences of characters 'a' to 'z'.
 *    - Generate a unique signature using character-frequency
 *      pairs separated by a delimiter.
 *
 * 3. Example signatures:
 *    "eat" -> "a1#e1#t1#"
 *    "tea" -> "a1#e1#t1#"
 *    "tan" -> "a1#n1#t1#"
 *
 *    Anagrams always produce identical signatures.
 *    The delimiter ensures frequency values are unambiguous.
 *
 * 4. Use computeIfAbsent() to create a list for each new key.
 *    Append the current string to its corresponding group.
 *
 * 5. Return all grouped values from the HashMap.
 *
 * Complexity:
 * Let:
 *   N = Number of strings.
 *   K = Maximum length of a string.
 *
 * Time Complexity: O(N * (K + 26)) = O(N * K)
 *   - Frequency counting takes O(K) per string.
 *   - Constructing the signature scans 26 characters.
 *   - HashMap operations are O(1) on average for
 *     bounded-size signatures under these constraints.
 *
 * Space Complexity: O(N * K) including the output.
 *   - The map stores references to all N input strings.
 *   - Frequency signatures require O(N) space for the
 *     fixed 26-character alphabet.
 *   - Each frequency array uses O(26) temporary space.
 *   - Output groups reference the original strings.
 *
 * Assumptions:
 *   - Input strings contain lowercase English letters only.
 *   - HashMap does not guarantee group ordering.
 */

public class Q49_GroupAnagram {

	public static void main(String[] args) {

		String[] strs = new String[] { "eat", "tea", "tan", "ate", "nat", "bat" };

		List<List<String>> response = groupAnagrams(strs);

		System.out.println(response);
	}

	public static List<List<String>> groupAnagrams(String[] strs) {

		Map<String, List<String>> map = new HashMap<>();

		for (String str : strs) {

			String key = getKey(str);

			map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
		}

		List<List<String>> response = new ArrayList<>();

		for (List<String> list : map.values()) {
			response.add(list);
		}

		return response;
	}

	private static String getKey(String str) {

		int[] freq = getFrequencyArray(str);

		StringBuilder sb = new StringBuilder();

		Character delimiter = '#';

		for (int i = 0; i < 26; ++i) {

			if (freq[i] > 0) {

				sb.append((char) ('a' + i)).append(freq[i]).append(delimiter);
			}
		}

		return sb.toString();
	}

	private static int[] getFrequencyArray(String str) {

		int[] freq = new int[26];

		// Populate frequency array.
		for (char ch : str.toCharArray()) {
			freq[ch - 'a']++;
		}

		return freq;
	}
}