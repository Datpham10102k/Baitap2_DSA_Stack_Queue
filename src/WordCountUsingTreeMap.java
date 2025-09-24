import java.util.Map;
import java.util.TreeMap;

public class WordCountUsingTreeMap {
    public static void main(String[] args) {
        String text = "Làng Nành lợn nái năm nay lọt lòng. Lúa non nắng lửa nản lòng. Lão nông nức nở lấy nong nia về";
        System.out.println("Chuỗi ban đầu là: " + text);
        countWordFrequency(text);
    }
    public static void countWordFrequency(String text) {
        String[] words = text.toLowerCase().split("\\s+");
        Map<String, Integer> wordMap = new TreeMap<>();
        for (String word : words) {
            if (wordMap.containsKey(word)) {
                wordMap.put(word, wordMap.get(word) + 1);
            }else {
                wordMap.put(word, 1);
            }
        }
        System.out.println("\nSố lần xuâ hiện của các từ là: ");
        for ( Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
