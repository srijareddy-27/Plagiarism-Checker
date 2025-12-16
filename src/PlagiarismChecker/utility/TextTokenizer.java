package PlagiarismChecker.utility;


import java.util.ArrayList;
import java.util.List;

public class TextTokenizer {

    // Tokenize using regex split
    public static List<String> tokenize(String text) {
        List<String> words = new ArrayList<>();

        if (text == null || text.isEmpty())
            return words;

        // Split by non-alphabetic characters
        String[] tokens = text.toLowerCase().split("[^a-zA-Z]+");

        for (String token : tokens) {
            if (!token.isBlank()) {
                words.add(token);
            }
        }
        return words;
    }
}