import java.util.ArrayList;

public class RotateArrayListByKPositions {
    public static ArrayList<Integer> rotateRight(ArrayList<Integer> list, int k) {
        int size = list.size();
        if (size == 0) {
            return new ArrayList<>();
        }

        k %= size;
        ArrayList<Integer> result = new ArrayList<>(size);
        result.addAll(list.subList(size - k, size));
        result.addAll(list.subList(0, size - k));
        return result;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        int[] sample = {1, 2, 3, 4, 5};
        for (int value : sample) {
            list.add(value);
        }

        System.out.println(rotateRight(list, 2));
    }
}