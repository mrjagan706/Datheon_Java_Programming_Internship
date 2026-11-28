
import java.io.*;
import java.util.*;

public class WordAnalyzer {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new FileReader("sample_article.txt")
        );

        StringBuilder content = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            content.append(line).append(" ");
        }

        br.close();

        String originalText = content.toString().trim();

        // Count sentences
        String[] sentences = originalText.split("[.!?]+");

        int totalSentences = 0;

        for (String sentence : sentences) {
            if (!sentence.trim().isEmpty()) {
                totalSentences++;
            }
        }

        // Convert into lowercase
        String text = originalText.toLowerCase();

        // Remove punctuation
        text = text.replaceAll("[^a-z0-9\\s]", "");

        // Split words
        String[] words = text.trim().split("\\s+");

        // Create HashMap
        HashMap<String, Integer> frequency = new HashMap<>();

        int totalWords = 0;

        // Count words
        for (String word : words) {

            if (!word.isEmpty()) {

                totalWords++;

                frequency.put(
                    word,
                    frequency.getOrDefault(word, 0) + 1
                );
            }
        }

        // Calculate average
        double averageLength = 0;

        if (totalSentences > 0) {
            averageLength = (double) totalWords / totalSentences;
        }

        // Display results
        System.out.println("===== WORD ANALYSIS =====");

        System.out.println("Total Words: " + totalWords);

        System.out.println("Unique Words: " + frequency.size());

        System.out.println("Total Sentences: " + totalSentences);

        System.out.println("Average Sentence Length: " + averageLength);

        // Display complete word frequency
        System.out.println("\n===== WORD FREQUENCY =====");

        for (String word : frequency.keySet()) {

            System.out.println(word + " : " + frequency.get(word));
        }

        // Convert HashMap into ArrayList
        List<Map.Entry<String, Integer>> list =
            new ArrayList<>(frequency.entrySet());

        // Sort in descending order
        Collections.sort(list, (a, b) ->
            b.getValue().compareTo(a.getValue())
        );

        // Display Top 10 words
        System.out.println("\n===== TOP 10 FREQUENT WORDS =====");

        int count = 0;

        for (Map.Entry<String, Integer> entry : list) {

            if (count == 10) {
                break;
            }

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );

            count++;
        }
    }
}
