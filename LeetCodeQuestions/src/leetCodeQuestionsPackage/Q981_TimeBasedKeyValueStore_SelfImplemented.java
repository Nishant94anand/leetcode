package leetCodeQuestionsPackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * LeetCode Q981 - Time Based Key-Value Store
 *
 * 📘 Problem:
 *
 * Design a time-based key-value data structure that can store multiple values
 * for the same key at different timestamps.
 *
 * The data structure supports two operations:
 *
 * 1. set(key, value, timestamp)
 * 2. get(key, timestamp)
 *
 * The get operation must return the value associated with the largest
 * timestamp that is less than or equal to the requested timestamp.
 *
 * If no such timestamp exists, return an empty string.
 *
 * 🧩 Example:
 *
 * Operations:
 *
 * set("love", "high", 10)
 * set("love", "low", 20)
 *
 * Queries:
 *
 * get("love", 5)   → ""
 * get("love", 10)  → "high"
 * get("love", 15)  → "high"
 * get("love", 20)  → "low"
 * get("love", 25)  → "low"
 *
 * For key "love", the stored data is:
 *
 * Timestamp : 10    20
 * Value     : high  low
 *
 * For get("love", 15), timestamp 10 is the largest timestamp <= 15,
 * therefore "high" is returned.
 *
 * ⚙️ Approach:
 *
 * The LeetCode constraints guarantee that timestamps for the same key are
 * strictly increasing when set() is called.
 *
 * Therefore, instead of using TreeMap, we can maintain two parallel Lists
 * for every key:
 *
 * timestampKeys → [10, 20, 30, 40]
 * values        → [A,  B,  C,  D]
 *
 * The same index represents one timestamp-value pair.
 *
 * For example:
 *
 * timestampKeys[2] = 30
 * values[2]        = "C"
 *
 * Since timestamps arrive in increasing order, new values can simply be
 * appended to the end of both lists.
 *
 * Therefore set() takes O(1) amortized time.
 *
 * 🧠 Core Challenge - get():
 *
 * The get operation needs to find:
 *
 *     Largest timestamp <= requested timestamp
 *
 * This is a classic Binary Search variant.
 *
 * Instead of stopping when an exact match is found, we keep searching toward
 * the RIGHT whenever the current timestamp is a valid candidate.
 *
 * Example:
 *
 * timestamps = [10, 20, 30, 40, 50]
 * target     = 37
 *
 * 30 <= 37, so index 2 is a valid candidate.
 *
 * But there may be a larger valid timestamp, so we continue searching to
 * the right.
 *
 * 40 > 37, so the search moves left.
 *
 * Final answer:
 *
 *     30
 *
 * This is commonly known as finding the "floor" or the "rightmost value
 * less than or equal to the target".
 *
 * 🔍 Binary Search Logic:
 *
 * If:
 *
 *     timestamps[mid] <= target
 *
 * then mid is a valid candidate.
 *
 * Store mid as the current answer and continue searching right:
 *
 *     left = mid + 1
 *
 * This checks whether a larger valid timestamp exists.
 *
 * Otherwise:
 *
 *     timestamps[mid] > target
 *
 * so mid cannot be the answer.
 *
 * Search left:
 *
 *     right = mid - 1
 *
 * 🧩 Data Structure:
 *
 * HashMap<String, TimeKeyedValues>
 *
 * Each key maps to its own TimeKeyedValues object.
 *
 * TimeKeyedValues contains two parallel lists:
 *
 *     timestampKeys
 *     values
 *
 * This gives:
 *
 *     set() → append to both lists
 *     get() → binary search timestampKeys
 *
 * 🧮 Complexity Analysis:
 *
 * Let N be the number of timestamps stored for a particular key.
 *
 * set():
 *
 *     O(1) amortized
 *
 * Since timestamps are guaranteed to arrive in increasing order, the new
 * timestamp and value are appended to the lists.
 *
 * get():
 *
 *     O(log N)
 *
 * Binary search is performed over the timestamps belonging to the key.
 *
 * Space:
 *
 *     O(N)
 *
 * All timestamp-value pairs are stored.
 *
 * 🧠 Key Insights:
 *
 * - Do not need TreeMap for this problem.
 * - The increasing timestamp constraint allows direct append operations.
 * - Two parallel Lists can represent timestamp-value pairs efficiently.
 * - get() is a "rightmost element <= target" Binary Search problem.
 * - Finding an exact match is not enough; a valid smaller timestamp may be
 *   the answer.
 * - The current best candidate is preserved while Binary Search continues
 *   toward the right.
 *
 * 🔍 Related Topics:
 *
 * HashMap, Binary Search, ArrayList, Ordered Data, Floor Search,
 * Design Problems
 *
 * Author: Nishant Anand
 * Repository: DSA Learning
 
 * Overview:
 *   Store per-key values tagged by timestamp; return the latest value not newer than a query timestamp.
 *
 * Complexity:
 *   Amortized O(1) append per set and O(log p) get for p entries of a key, with O(total entries) storage.
 *
 */
public class Q981_TimeBasedKeyValueStore_SelfImplemented {

	/**
	 * Local testing harness for the TimeMap implementation.
	 *
	 * The harness follows the same operation sequence used by LeetCode:
	 *
	 *     TimeMap
	 *     set
	 *     set
	 *     get
	 *     get
	 *     ...
	 *
	 * The responses are collected into a List so the complete output can be
	 * inspected after all operations are executed.
	 *
	 * @param args Command-line arguments
	 * @throws Exception If the number of actions and payloads do not match
	 */
	public static void main(String[] args) throws Exception {

		// Example LeetCode test case:
		//		String[] actions = new String[] {
		//				"TimeMap", "set", "get", "get", "set", "get", "get"
		//		};
		//
		//		String[][] payloads = new String[][] {
		//				{},
		//				{ "foo", "bar", "1" },
		//				{ "foo", "1" },
		//				{ "foo", "3" },
		//				{ "foo", "bar2", "4" },
		//				{ "foo", "4" },
		//				{ "foo", "5" }
		//		};

		String[] actions = new String[] { "TimeMap", "set", "set", "get", "get", "get", "get", "get" };

		String[][] payloads = new String[][] { {}, { "love", "high", "10" }, { "love", "low", "20" }, { "love", "5" },
				{ "love", "10" }, { "love", "15" }, { "love", "20" }, { "love", "25" } };

		List<String> responses = new ArrayList<>();

		/*
		 * Every operation must have a corresponding payload.
		 *
		 * For example:
		 *
		 *     "set" → { "key", "value", "timestamp" }
		 *     "get" → { "key", "timestamp" }
		 *     "TimeMap" → {}
		 */
		if (actions.length != payloads.length) {
			throw new Exception("Invalid input");
		}

		TimeMap timeMap = null;

		for (int i = 0; i < actions.length; ++i) {

			String action = actions[i];
			String[] payload = payloads[i];

			String key;
			String value;
			int timestamp;

			switch (action) {

			case "TimeMap":

				/*
				 * Initialize the TimeMap data structure.
				 */
				timeMap = new Q981_TimeBasedKeyValueStore_SelfImplemented.TimeMap();

				System.out.println("==> Initialized");

				// Constructor does not return a value.
				responses.add(null);

				break;

			case "set":

				key = payload[0];
				value = payload[1];
				timestamp = Integer.parseInt(payload[2]);

				timeMap.set(key, value, timestamp);

				System.out.println("\n==== Set ==== \n");
				System.out.println(timeMap);

				// set() has no return value.
				responses.add(null);

				break;

			case "get":

				key = payload[0];
				timestamp = Integer.parseInt(payload[1]);

				String val = timeMap.get(key, timestamp);

				System.out.println("\n=== Get ===\n");
				System.out.println(val);

				responses.add(val);

				break;

			default:
				throw new Exception("Invalid payload");
			}
		}

		System.out.println("\nResponses: " + responses);
	}

	/**
	 * Time-based key-value store.
	 *
	 * Maintains a mapping:
	 *
	 *     key → timestamped values
	 *
	 * Each key gets its own TimeKeyedValues object containing timestamps and
	 * their corresponding values.
	 */
	static class TimeMap {

		Map<String, TimeKeyedValues> timeMap;

		/**
		 * Creates an empty TimeMap.
		 */
		public TimeMap() {
			timeMap = new HashMap<>();
		}

		/**
		 * Stores a value for a key at the specified timestamp.
		 *
		 * If the key does not exist yet, a new TimeKeyedValues object is
		 * created for it.
		 *
		 * Because timestamps for a given key are guaranteed to arrive in
		 * increasing order, the timestamp and value can simply be appended.
		 *
		 * @param key Key associated with the value
		 * @param value Value to store
		 * @param timestamp Timestamp at which the value becomes active
		 */
		public void set(String key, String value, int timestamp) {

			TimeKeyedValues timeKeyedValues = timeMap.get(key);

			/*
			 * Create the timestamp-value storage for this key on first use.
			 */
			if (timeKeyedValues == null) {
				timeKeyedValues = new TimeKeyedValues();
				timeMap.put(key, timeKeyedValues);
			}

			timeKeyedValues.add(timestamp, value);
		}

		/**
		 * Retrieves the value associated with the largest timestamp that is
		 * less than or equal to the requested timestamp.
		 *
		 * Example:
		 *
		 * Stored:
		 *
		 *     timestamp = 10 → "high"
		 *     timestamp = 20 → "low"
		 *
		 * get("love", 15) returns "high".
		 *
		 * @param key Key to search for
		 * @param timestamp Requested timestamp
		 *
		 * @return Value associated with the latest valid timestamp, or an empty
		 *         string if no valid timestamp exists
		 */
		public String get(String key, int timestamp) {

			TimeKeyedValues timeKeyedValues = timeMap.get(key);

			/*
			 * Key does not exist, so there cannot be a matching timestamp.
			 */
			if (timeKeyedValues == null) {
				return "";
			}

			/*
			 * Find the index of the largest timestamp <= requested timestamp.
			 */
			Integer closestKeyIndex = timeKeyedValues.floorKeyIndex(timestamp);

			if (closestKeyIndex == null) {
				return "";
			}

			/*
			 * timestampKeys and values are parallel lists.
			 *
			 * Therefore, the same index gives us the corresponding value.
			 */
			return timeKeyedValues.getFromIndex(closestKeyIndex);
		}
	}

	/**
	 * Stores timestamp-value pairs for a single key.
	 *
	 * Two parallel lists are maintained:
	 *
	 *     timestampKeys → [10, 20, 30]
	 *     values        → ["A", "B", "C"]
	 *
	 * The timestamp at index i corresponds to the value at index i.
	 *
	 * Because timestamps are guaranteed to be strictly increasing, the
	 * timestampKeys list remains sorted automatically.
	 */
	static class TimeKeyedValues {

		List<Integer> timestampKeys;
		List<String> values;

		/**
		 * Creates empty timestamp and value lists.
		 */
		public TimeKeyedValues() {
			timestampKeys = new ArrayList<>();
			values = new ArrayList<>();
		}

		/**
		 * Finds the index of the largest timestamp that is less than or equal
		 * to the requested timestamp.
		 *
		 * This is a Binary Search variant commonly called a floor search.
		 *
		 * Example:
		 *
		 *     timestampKeys = [10, 20, 30, 40]
		 *     target        = 35
		 *
		 * The answer is index 2 because:
		 *
		 *     timestampKeys[2] = 30
		 *
		 * and 30 is the largest timestamp <= 35.
		 *
		 * The important part of this Binary Search is that when
		 * timestampKeys[midIndex] <= timestamp, midIndex is a valid candidate.
		 *
		 * However, there may be a larger valid candidate to the right.
		 *
		 * Therefore:
		 *
		 *     floorKeyIndex = midIndex
		 *     left = midIndex + 1
		 *
		 * We continue searching toward the right.
		 *
		 * @param timestamp Timestamp for which the floor index is required
		 *
		 * @return Index of the largest timestamp <= timestamp, or null if no
		 *         such timestamp exists
		 */
		public Integer floorKeyIndex(int timestamp) {

			/*
			 * No timestamp can satisfy the condition if the list is empty.
			 *
			 * Similarly, if the smallest timestamp is already greater than the
			 * requested timestamp, there is no valid floor.
			 */
			if (timestampKeys.isEmpty() || timestampKeys.get(0) > timestamp) {

				return null;
			}

			int left = 0;
			int right = timestampKeys.size() - 1;

			/*
			 * Stores the best valid candidate found so far.
			 *
			 * We do not immediately return when a valid timestamp is found
			 * because a larger valid timestamp may exist further to the right.
			 */
			Integer floorKeyIndex = null;

			while (left <= right) {

				int midIndex = (left + right) / 2;

				/*
				 * Current timestamp is valid.
				 *
				 * Save it as the current best candidate and continue searching
				 * the right half for a potentially larger valid timestamp.
				 */
				if (timestampKeys.get(midIndex) <= timestamp) {

					floorKeyIndex = midIndex;
					left = midIndex + 1;

				} else {

					/*
					 * Current timestamp is greater than the requested
					 * timestamp, so it cannot be the answer.
					 *
					 * Search the left half.
					 */
					right = midIndex - 1;
				}
			}

			return floorKeyIndex;
		}

		/**
		 * Appends a timestamp-value pair.
		 *
		 * The LeetCode constraint guarantees that timestamps for the same key
		 * arrive in strictly increasing order, so no sorting or insertion at
		 * an intermediate index is required.
		 *
		 * @param key Timestamp associated with the value
		 * @param value Value associated with the timestamp
		 */
		public void add(int key, String value) {

			timestampKeys.add(key);
			values.add(value);
		}

		/**
		 * Retrieves the value stored at a given index.
		 *
		 * The index is shared by both parallel lists.
		 *
		 * @param index Index of the timestamp-value pair
		 *
		 * @return Value stored at the specified index
		 */
		public String getFromIndex(int index) {
			return values.get(index);
		}
	}
}