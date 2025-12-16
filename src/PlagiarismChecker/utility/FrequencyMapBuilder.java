package PlagiarismChecker.utility;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FrequencyMapBuilder {

    public static Map<String, Integer> buildFrequencyMap(List<String> tokens) {
        Map<String, Integer> freq = new HashMap<>();

        for (String token : tokens) {
            freq.put(token, freq.getOrDefault(token, 0) + 1);
        }

        return freq;
    }
}