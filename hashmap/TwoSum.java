import java.util.HashMap;

public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> indexByValue = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (indexByValue.containsKey(complement)) {
                return new int[] {indexByValue.get(complement), i};
            }
            indexByValue.put(nums[i], i);
        }

        return new int[0];
    }

    public static void main(String[] args) {
        int[] sample = {2, 7, 11, 15};
        int[] result = twoSum(sample, 9);
        System.out.println(java.util.Arrays.toString(result));
    }
}