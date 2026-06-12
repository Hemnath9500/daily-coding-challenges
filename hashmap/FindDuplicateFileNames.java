import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FindDuplicateFileNames {
    public static List<String> findDuplicates(String[] files) {
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String file : files) {
            counts.put(file, counts.getOrDefault(file, 0) + 1);
        }

        List<String> duplicates = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > 1) {
                duplicates.add(entry.getKey());
            }
        }

        return duplicates;
    }

    public static void main(String[] args) {
        String[] sample = {"resume.pdf", "photo.png", "resume.pdf"};
        System.out.println(findDuplicates(sample));
    }
}