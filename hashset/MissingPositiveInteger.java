import java.util.HashSet;

public class MissingPositiveInteger {
    public static int firstMissingPositive(int[] nums) {
        HashSet<Integer> positives = new HashSet<>();
        for (int num : nums) {
            if (num > 0) {
                positives.add(num);
            }
        }

        int candidate = 1;
        while (positives.contains(candidate)) {
            candidate++;
        }

        return candidate;
    }

    public static void main(String[] args) {
        int[] sample = {3, 4, -1, 1};
        System.out.println(firstMissingPositive(sample));
    }
}