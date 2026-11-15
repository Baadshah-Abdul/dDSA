import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class wordCount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter: ");
        String text = scanner.nextLine();

        String[] words = text.trim().split("\\s+");

        Map<String, Integer> wordCounts = new HashMap<>();

        for (String w : words) {
            String cleanWord = w.toLowerCase();

            if (wordCounts.containsKey(cleanWord)) {
                int current = wordCounts.get(cleanWord);
                wordCounts.put(cleanWord, current + 1);
            } else {
                wordCounts.put(cleanWord, 1);
            }
        }

        System.out.println("Words: ");
        
        String mostFrequentWord = "";
        int max = 0;

        for (Map.Entry<String, Integer> entry : wordCounts.entrySet()) {
            String word = entry.getKey();
            int count = entry.getValue();
            
            if (count > max) {
                max = count;
                mostFrequentWord = word;
            }
        }
        System.out.println("Most frequent word: " + mostFrequentWord + "  "+ max + " times");

        scanner.close();
    }
}