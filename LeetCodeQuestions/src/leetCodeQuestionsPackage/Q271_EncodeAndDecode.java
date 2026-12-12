package leetCodeQuestionsPackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode Q271 - Encode and Decode Strings
 * ----------------------------------------
 * 📘 Overview:
 * Design an algorithm to encode a list of strings into a single string
 * and decode it back to the original list.
 *
 * The solution must correctly handle:
 * - Empty strings
 * - Spaces
 * - Special characters
 * - Delimiters appearing inside strings
 *
 * This implementation uses a metadata-based encoding scheme where
 * lengths of all strings are stored first, followed by the actual text.
 *
 * 🧩 Examples:
 * Input  : ["hello", "world"]
 * Encoded: "5,5,#helloworld"
 * Output : ["hello", "world"]
 *
 * Input  : ["", "abc", "#,#"]
 * Encoded: "0,3,3,#abc#,#"
 * Output : ["", "abc", "#,#"]
 *
 * ⚙️ Approach:
 * Encoding:
 * 1. Store length of every string separated by commas.
 * 2. Append a text delimiter (#).
 * 3. Append all strings together.
 *
 * Example:
 * ["cat", "hello"]
 *
 * Length Section:
 * 3,5,
 *
 * Text Section:
 * cathello
 *
 * Encoded:
 * 3,5,#cathello
 *
 * Decoding:
 * 1. Split metadata and text sections.
 * 2. Extract individual lengths.
 * 3. Use lengths to reconstruct original strings.
 *
 * 🧮 Complexity Analysis:
 * Time  : O(n)
 * Space : O(n)
 *
 * where n = total number of characters across all strings.
 *
 * 🧠 Key Insights:
 * - Actual string contents are never parsed using delimiters.
 * - Delimiters inside user strings do not affect correctness.
 * - Length metadata uniquely determines string boundaries.
 * - Similar idea is used in serialization protocols.
 *
 * 🔍 Related Topics:
 * String Manipulation, Design, Serialization
 *
 * ----------------------------------------
 * Author: Nishant Anand
 * Repository: LeetCode
 
 * Complexity:
 *   O(total encoded characters) time and O(total encoded characters) output/storage.
 *
 */
public class Q271_EncodeAndDecode {

	/**
	 * Delimiter used to separate string lengths in the metadata section.
	 *
	 * Example:
	 * 5,3,8,
	 */
	private static final Character LENGTH_DELIMITER = ',';

	/**
	 * Delimiter used to separate metadata section and actual text section.
	 *
	 * Example:
	 * 5,3,#hellocat
	 */
	private static final Character TEXT_DELIMITER = '#';

	public static void main(String[] args) {

		// Sample input for testing
		List<String> strs = Arrays.asList(" ");

		// Encode list of strings into a single string
		String encoded = encode(strs);

		System.out.println("Original: " + strs);
		System.out.println("Encoded: " + encoded);

		// Decode back to original list
		List<String> decoded = decode(encoded);

		System.out.println("\nDecoded:\n" + decoded);

		// Validate size consistency
		System.out.println("Length: ");

		int originalSize = strs.size();
		int decodedSize = decoded.size();

		System.out.println("Original: " + originalSize);
		System.out.println("Decoded: " + decodedSize);
		System.out.println("Size match: " + (originalSize == decodedSize));

		// Validate content consistency
		if (originalSize == decodedSize) {

			for (int i = 0; i < decodedSize; ++i) {

				System.out.println("\n==== String #" + (i + 1));

				String originalString = strs.get(i);
				String decodedString = decoded.get(i);

				System.out.println("Original String: " + originalString);
				System.out.println("Decoded String: " + decodedString);
				System.out.println("Match: " + (originalString.equals(decodedString)));
			}
		}
	}

	/**
	 * Encodes a list of strings into a single string.
	 *
	 * Encoding Format:
	 *
	 * Metadata Section:
	 * length1,length2,length3,...
	 *
	 * Text Section:
	 * concatenated text values
	 *
	 * Example:
	 * ["cat", "hello"]
	 *
	 * Encoded:
	 * 3,5,#cathello
	 *
	 * @param strs List of input strings
	 * @return Encoded string representation
	 */
	public static String encode(List<String> strs) {

		// Stores lengths of all strings
		StringBuilder lengthSb = new StringBuilder();

		// Stores concatenated text section
		StringBuilder strSb = new StringBuilder();

		for (String str : strs) {

			int len = str.length();

			// Add string length to metadata section
			lengthSb.append(len).append(LENGTH_DELIMITER);

			// Append actual text
			strSb.append(str);
		}

		// Non-empty input list
		if (!lengthSb.isEmpty()) {

			// Format:
			// lengths#text
			return lengthSb.append(TEXT_DELIMITER)
					.append(strSb)
					.toString();
		}

		// Empty list case
		return lengthSb.toString();
	}

	/**
	 * Decodes an encoded string back into the original list of strings.
	 *
	 * Steps:
	 * 1. Split metadata and text section.
	 * 2. Extract individual lengths.
	 * 3. Use lengths to reconstruct original strings.
	 *
	 * @param str Encoded string
	 * @return Original list of strings
	 */
	public static List<String> decode(String str) {

		List<String> list = new ArrayList<>();

		// Empty encoded string means empty input list
		if (str.length() > 0) {

			// Locate metadata-text separator
			int splitIndex = str.indexOf(TEXT_DELIMITER);

			// Extract metadata section
			String lengths = str.substring(0, splitIndex);

			// Extract text section
			String texts = str.substring(splitIndex + 1);

			// Convert metadata into individual lengths
			List<Integer> lengthList = getLengthList(lengths);

			// Reconstruct original strings
			addTextsToList(texts, lengthList, list);
		}

		return list;
	}

	/**
	 * Reconstructs original strings using the stored lengths.
	 *
	 * Example:
	 *
	 * Text:
	 * cathello
	 *
	 * Lengths:
	 * [3, 5]
	 *
	 * Reconstruction:
	 * cat
	 * hello
	 *
	 * @param texts Full text section
	 * @param lengthList List of string lengths
	 * @param list Output list
	 */
	private static void addTextsToList(String texts,
			List<Integer> lengthList,
			List<String> list) {

		int startIndex = 0;

		for (int length : lengthList) {

			String text = texts.substring(
					startIndex,
					startIndex + length);

			list.add(text);

			startIndex += length;
		}
	}

	/**
	 * Converts metadata section into a list of integer lengths.
	 *
	 * Example:
	 *
	 * Input:
	 * 3,5,2,
	 *
	 * Output:
	 * [3, 5, 2]
	 *
	 * @param lengths Metadata section
	 * @return List of string lengths
	 */
	private static List<Integer> getLengthList(String lengths) {

		String[] lenArray = lengths.split(LENGTH_DELIMITER.toString());

		List<Integer> list = new ArrayList<>();

		for (String len : lenArray) {
			list.add(Integer.parseInt(len));
		}

		return list;
	}
}