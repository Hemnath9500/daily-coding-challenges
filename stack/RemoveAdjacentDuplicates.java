public class RemoveAdjacentDuplicates {
    public static String removeDuplicates(String s) {
        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {
            int lastIndex = stack.length() - 1;
            if (lastIndex >= 0 && stack.charAt(lastIndex) == ch) {
                stack.deleteCharAt(lastIndex);
            } else {
                stack.append(ch);
            }
        }

        return stack.toString();
    }

    public static void main(String[] args) {
        System.out.println(removeDuplicates("abbaca"));
    }
}