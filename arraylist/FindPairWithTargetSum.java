import java.util.ArrayList;
import java.util.HashSet;

public class FindPairWithTargetSum {
    public static boolean hasPairWithSum(ArrayList<Integer> list, int target) {
        HashSet<Integer> seen = new HashSet<>();

        for (int value : list) {
            if (seen.contains(target - value)) {
                return true;
            }
            seen.add(value);
        }

        return false;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        int[] sample = {2, 7, 11, 15};
        for (int value : sample) {
            list.add(value);
        }

        System.out.println(hasPairWithSum(list, 9));
    }
}