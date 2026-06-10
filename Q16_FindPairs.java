import java.util.*;

public class Q16_FindPairs {
    public static void main(String[] args) {
        int[] arr = {1, 5, 3, 2, 4};
        int target = 6;

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            int complement = target - num;

            if (set.contains(complement)) {
                System.out.println("(" + complement + "," + num + ")");
            }
            set.add(num);
        }
    }
}