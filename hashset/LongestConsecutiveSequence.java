import java.util.HashSet;

public class LongestConsecutiveSequence {
    public static int longestConsecutive(int[] nums) {
        HashSet<Integer> values = new HashSet<>();
        for (int num : nums) {
            values.add(num);
        }

        int longest = 0;
        for (int num : values) {
            if (!values.contains(num - 1)) {
                int current = num;
                int length = 1;

                while (values.contains(current + 1)) {
                    current++;
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        int[] sample = {100, 4, 200, 1, 3, 2};
        System.out.println(longestConsecutive(sample));
    }
}