import java.util.ArrayList;
import java.util.Collections;

public class LeadersInArray {
    public static ArrayList<Integer> findLeaders(ArrayList<Integer> list) {
        ArrayList<Integer> leaders = new ArrayList<>();
        int maxFromRight = Integer.MIN_VALUE;

        for (int i = list.size() - 1; i >= 0; i--) {
            int value = list.get(i);
            if (value > maxFromRight) {
                leaders.add(value);
                maxFromRight = value;
            }
        }

        Collections.reverse(leaders);
        return leaders;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        int[] sample = {16, 17, 4, 3, 5, 2};
        for (int value : sample) {
            list.add(value);
        }

        System.out.println(findLeaders(list));
    }
}