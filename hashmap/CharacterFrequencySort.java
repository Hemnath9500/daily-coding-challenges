import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CharacterFrequencySort {
    public static String frequencySort(String s) {
        HashMap<Character, Integer> frequency = new HashMap<>();
        for (char ch : s.toCharArray()) {
            frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
        }

        List<Map.Entry<Character, Integer>> entries = new ArrayList<>(frequency.entrySet());
        entries.sort(Comparator.comparing(Map.Entry<Character, Integer>::getValue).reversed());

        StringBuilder result = new StringBuilder();
        for (Map.Entry<Character, Integer> entry : entries) {
            result.append(String.valueOf(entry.getKey()).repeat(entry.getValue()));
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(frequencySort("tree"));
    }
}