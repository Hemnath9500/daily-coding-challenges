import java.util.ArrayList;

public class RemoveConsecutiveDuplicates {
    public static ArrayList<Integer> removeConsecutiveDuplicates(ArrayList<Integer> list) {
        ArrayList<Integer> result = new ArrayList<>();

        for (int value : list) {
            if (result.isEmpty() || !result.get(result.size() - 1).equals(value)) {
                result.add(value);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        int[] sample = {1, 1, 2, 2, 2, 3, 1, 1, 4};
        for (int value : sample) {
            list.add(value);
        }

        System.out.println(removeConsecutiveDuplicates(list));
    }
}