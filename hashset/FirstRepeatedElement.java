import java.util.HashSet;

public class FirstRepeatedElement {
    public static int firstRepeated(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();

        for (int num : nums) {
            if (!seen.add(num)) {
                return num;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] sample = {2, 5, 1, 2, 3, 5};
        System.out.println(firstRepeated(sample));
    }
}