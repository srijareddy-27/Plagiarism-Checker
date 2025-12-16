package PlagiarismChecker.utility;

	import java.util.Map;

	public class CosineSimilarity {

	    public static double compute(Map<String, Integer> map1, Map<String, Integer> map2) {

	        double dot = 0.0;
	        double normA = 0.0;
	        double normB = 0.0;

	        // Dot product
	        for (String key : map1.keySet()) {
	            if (map2.containsKey(key)) {
	                dot += map1.get(key) * map2.get(key);
	            }
	        }

	        // Norm of vector A
	        for (int value : map1.values()) {
	            normA += value * value;
	        }

	        // Norm of vector B
	        for (int value : map2.values()) {
	            normB += value * value;
	        }

	        if (normA == 0 || normB == 0)
	            return 0.0;

	        return dot / (Math.sqrt(normA) * Math.sqrt(normB));
	    }
	}