public class Q17_MajorityElement {
    public static int majorityElement(int[] arr) {
        int count = 0;
        int candidate = 0;
        
        for (int num : arr) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }
        return candidate;
    }

    public static void main(String[] args) {
        int[] arr = {3, 2, 3};
        System.out.println("Majority Element: " + majorityElement(arr));
    }
}