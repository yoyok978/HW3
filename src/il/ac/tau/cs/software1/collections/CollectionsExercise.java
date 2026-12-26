package il.ac.tau.cs.software1.collections;

import java.util.*;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14

		Map<Character, Map<String, Integer>> countMap = new HashMap<>();

		for (Map<Character, Set<String>> map : mapsList) { // go over all Maps in List
			for (Character character : map.keySet()) { // go over all chars in each Map

				// if countMap doesn't contain the character, add it
				if (!countMap.containsKey(character)) {
					countMap.put(character, new HashMap<>());
				}

				Set<String> stringOfChar = map.get(character); // get all strings related to the character in this Map

				for (String str : stringOfChar) { // go over each string
					if (countMap.get(character).containsKey(str)) { // if there is already a count for str in relation to char
						countMap.get(character).put(str, countMap.get(character).get(str) + 1); // increase the count of str in relation to char by 1
					}
					else {
						countMap.get(character).put(str, 1); // set the count of str in relation to char to 1
					}
				}
			}
		}

		Map<Character, Integer> outputMap = new HashMap<>(); // create output map

		for (Character key : countMap.keySet()) { // go over all chars
			int max = 0;
			for (String value : countMap.get(key).keySet()) { // go over all strings related to char
				if (countMap.get(key).get(value) > max) { // change max if string count is bigger
					max = countMap.get(key).get(value);
				}
			}
			outputMap.put(key, max);
		}

		return outputMap;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> newLst = new ArrayList<>(lst);
		Collections.sort(newLst, (a, b) ->
				Double.compare(Math.cos(a % p), Math.cos(b % p)));
		return newLst;
	}
}
