import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class CommonUniqueElements {
    public static List<Integer> intersection(int[] arr1, int[] arr2) {
        HashSet<Integer> firstSet = new HashSet<>();
        for (int value : arr1) {
            firstSet.add(value);
        }

        HashSet<Integer> resultSet = new HashSet<>();
        for (int value : arr2) {
            if (firstSet.contains(value)) {
                resultSet.add(value);
            }
        }

        return new ArrayList<>(resultSet);
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 2, 3};
        int[] arr2 = {2, 2, 4};
        System.out.println(intersection(arr1, arr2));
    }
}