package il.ac.tau.cs.software1.collections;

import java.text.CharacterIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> newMap = new HashMap<Character,Integer>();
		
		Map<Character, Map<String, Integer>> stringCounter = new HashMap<Character,Map<String, Integer>>();
		
		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character ch: dict.keySet()){
				stringCounter.putIfAbsent(ch, new HashMap<>());
				for (String str : dict.get(ch)){
					Map<String, Integer> inner = stringCounter.get(ch);
					inner.put(str, inner.getOrDefault(str, 0) + 1);
				}
			}
		}

		for (Character ch : stringCounter.keySet()){
			Collection<Integer> counts = stringCounter.get(ch).values();
			int value = counts.isEmpty() ? 0 : Collections.max(counts);
			newMap.put(ch, value);
		}

		return newMap;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		});
		return result;
	}
}
