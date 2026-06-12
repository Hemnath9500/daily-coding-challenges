import java.util.ArrayList;

public class MoveZerosToEnd {
    public static void moveZerosToEnd(ArrayList<Integer> list) {
        int writeIndex = 0;

        for (int readIndex = 0; readIndex < list.size(); readIndex++) {
            if (list.get(readIndex) != 0) {
                list.set(writeIndex++, list.get(readIndex));
            }
        }

        while (writeIndex < list.size()) {
            list.set(writeIndex++, 0);
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        int[] sample = {0, 1, 0, 3, 12};
        for (int value : sample) {
            list.add(value);
        }

        moveZerosToEnd(list);
        System.out.println(list);
    }
}