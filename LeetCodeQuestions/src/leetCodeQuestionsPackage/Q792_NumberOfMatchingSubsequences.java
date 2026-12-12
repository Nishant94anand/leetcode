package leetCodeQuestionsPackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode Q792 - Number of Matching Subsequences
 * ----------------------------------------
 *
 * Overview:
 *   Count how many words appear as subsequences of a base string.
 *
 * Example:
 *   s="abcde", words=["a","bb","acd","ace"] -> 3.
 *
 * Approach:
 *   Preindex character occurrence positions in s, then advance through sorted positions for each word without rescanning s from its start.
 *
 * Complexity:
 *   Building positions O(|s|); current per-word list scans can take O(|s|*total word length) worst case; O(|s|) index space plus per-word state.
 *
 */

public class Q792_NumberOfMatchingSubsequences {

	public static void main(String[] args) {
		String s = "abcde";
		String[] words = new String[] {"a","bb","acd","ace"};
		
		int match = numMatchingSubseq(s, words);
		
		System.out.println("Match: " + match);
	}

	public static int numMatchingSubseq(String s, String[] words) {
		Map<Character, List<Integer>> positionsMap = getPositionsMap(s);
		int matchingSubseq = 0;
		
		for (String word : words) {
			if (isMatchingSubseq(word, positionsMap)) {
				matchingSubseq++;
			}
		}
		
		return matchingSubseq;
	}

	private static boolean isMatchingSubseq(String word, Map<Character, List<Integer>> positionsMap) {
		int lastIndex = -1;
		Map<Character, Integer> charToLastUsedListIndexMap = new HashMap<>();
		
		for (int i=0; i< word.length(); ++i) {
			char ch = word.charAt(i);
			
			if (!positionsMap.containsKey(ch)) {
				return false;
			}
			
			if (!charToLastUsedListIndexMap.containsKey(ch)) {
				charToLastUsedListIndexMap.put(ch, -1);
			}
			
//			int charLastUsedListIndex = charToLastUsedListIndexMap.get(ch);
			
			List<Integer> indexList = positionsMap.get(ch);
			
			int listIndex = charToLastUsedListIndexMap.get(ch) + 1;
			
			while (listIndex < indexList.size()) {
				if (indexList.get(listIndex) <= lastIndex) {
					listIndex++;
				} else {
					break;
				}
			}
			
			boolean found = listIndex < indexList.size();
			
			if (found) {
				charToLastUsedListIndexMap.put(ch, listIndex);
				lastIndex = indexList.get(listIndex);
			} else {
				return false;
			}
			
		}
		
		return true;
	}

	private static Map<Character, List<Integer>> getPositionsMap(String s) {
		Map<Character, List<Integer>> positionsMap = new HashMap<>();
		
		for (int i=0; i<s.length(); ++i) {
			char ch = s.charAt(i);
			if (!positionsMap.containsKey(ch)) {
				positionsMap.put(ch, new ArrayList<>());
			}
			
			positionsMap.get(ch).add(i); // it always stays sorted.
		}
		return positionsMap;
	}

}

class Node {
	private int ch;
	private Node next;
	
	public Node(int ch) {
		this.ch = ch;
	}

	public int getCh() {
		return ch;
	}

	public void setCh(int ch) {
		this.ch = ch;
	}

	public Node getNext() {
		return next;
	}

	public void setNext(Node next) {
		this.next = next;
	}
	
	
}
