package leetCodeQuestionsPackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.TreeMap;

/**
 * LeetCode Q981 - Time Based Key-Value Store (TreeMap)
 * ----------------------------------------
 *
 * Overview:
 *   Store timestamped values per key and query the latest value at or before a given timestamp.
 *
 * Example:
 *   set("love","high",10), set("love","low",20), get("love",15) -> "high".
 *
 * Approach:
 *   Use HashMap<String,TreeMap<Integer,String>>; floorKey locates the latest eligible timestamp.
 *
 * Complexity:
 *   O(log p) set/get for p timestamps per key; O(total entries) storage.
 *
 */

public class Q981_TimeBasedKeyValueStore {

	public static void main(String[] args) throws Exception {
		//		String[] actions = new String[] { "TimeMap", "set", "get", "get", "set", "get", "get" };
		//		String[][] payloads = new String[][] { {}, { "foo", "bar", "1" }, { "foo", "1" }, { "foo", "3" },
		//				{ "foo", "bar2", "4" }, { "foo", "4" }, { "foo", "5" } };

		String[] actions = new String[] { "TimeMap", "set", "set", "get", "get", "get", "get", "get" };
		String[][] payloads = new String[][] { {}, { "love", "high", "10" }, { "love", "low", "20" }, { "love", "5" },
				{ "love", "10" }, { "love", "15" }, { "love", "20" }, { "love", "25" } };

		List<String> responses = new ArrayList<>();

		if (actions.length != payloads.length) {
			throw new Exception("Invalid input");
		}

		TimeMap timeMap = null;

		for (int i = 0; i < actions.length; ++i) {
			String action = actions[i];
			String[] payload = payloads[i];
			String key, value;
			int timestamp;

			switch (action) {
			case "TimeMap":
				timeMap = new Q981_TimeBasedKeyValueStore.TimeMap();
				System.out.println("==> Initialized");
				responses.add(null);
				break;
			case "set":
				key = payload[0];
				value = payload[1];
				timestamp = Integer.parseInt(payload[2]);
				timeMap.set(key, value, timestamp);
				System.out.println("\n==== Set ==== \n");
				System.out.println(timeMap);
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

	static class TimeMap {
		Map<String, TreeMap<Integer, String>> timeMap;

		public TimeMap() {
			timeMap = new HashMap<>();
		}

		public void set(String key, String value, int timestamp) {
			if (!timeMap.containsKey(key)) {
				timeMap.put(key, new TreeMap<Integer, String>());
			}

			Map<Integer, String> timeMapOfKey = timeMap.get(key);

			timeMapOfKey.put(timestamp, value);
		}

		public String get(String key, int timestamp) {
			String value = "";

			if (timeMap.containsKey(key)) {
				TreeMap<Integer, String> treeMap = timeMap.get(key);
				/*int closestKey = getClosestLesserKey(treeMap.navigableKeySet(), timestamp);
				
				if (treeMap.containsKey(closestKey)) {
					value = treeMap.get(closestKey);
				}*/

				Integer closestKey = treeMap.floorKey(timestamp);
				if (closestKey != null) {
					value = treeMap.get(closestKey);
				}

			}

			return value;
		}

		/*private int getClosestLesserKey(NavigableSet<Integer> navigableKeySet, int timestamp) {
			int closestKey = -1;
			if (navigableKeySet.contains(timestamp)) {
				return timestamp;
			}
		
			ArrayList<Integer> keys = new ArrayList<>(navigableKeySet);
		
			int left = 0, right = keys.size() - 1;
		
			while (left <= right) {
				if (keys.get(left) > timestamp) {
					break;
				}
		
				if (left == right) {
					closestKey = keys.get(left);
					break;
				}
		
				int mid = (left + right) / 2;
		
				if (keys.get(mid) <= timestamp) {
					closestKey = keys.get(mid);
		
					left = mid + 1;
				} else {
					right = mid - 1;
				}
			}
		
			return closestKey;
		
		}*/
	}
}
