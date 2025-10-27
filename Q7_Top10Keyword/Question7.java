import java.io.*;
import java.util.*;

public class Question7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file path (.txt only): ");
        String filePath = sc.nextLine();

        Map<String, Integer> top10 = getTop10Keywords(filePath);
        if (top10 != null) {
            System.out.println("\nTop 10 keywords:");
            top10.forEach((word, count) ->
                System.out.println(word + " : " + count)
            );
        }
    }

    public static Map<String, Integer> getTop10Keywords(String filePath) {
        File file = new File(filePath);
        /* Accept file path and allow .txt file only. */
        if (!file.exists() || !filePath.toLowerCase().endsWith(".txt")) {
            System.out.println("Error: file must exist and must be a .txt file.");
            return null;
        }

        Map<String, Integer> wordCount = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                /* The keywords count is case insensitive (ie. Apple and apple is keyword) */
                String[] words = line.toLowerCase().split("[^a-z]+");

                /* Return keywords and it’s count. */
                for (String w : words) {
                    if (w.isEmpty()) {
                        continue;
                    }
                    if (wordCount.containsKey(w)) {
                        int currentCount = wordCount.get(w);
                        int newCount = currentCount + 1;
                        wordCount.put(w, newCount);
                    } else {
                        wordCount.put(w, 1);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return null;
        }

        /* (from highest to lowest by occurrences in the text)  */
        List<Map.Entry<String, Integer>> sorted =
                new ArrayList<>(wordCount.entrySet());
        sorted.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        /* Return top 10 keywords and it’s count. */
        Map<String, Integer> top10 = new LinkedHashMap<>();
        for (int i = 0; i < Math.min(10, sorted.size()); i++) {
            Map.Entry<String, Integer> e = sorted.get(i);
            top10.put(e.getKey(), e.getValue());
        }
        return top10;
    }
}

