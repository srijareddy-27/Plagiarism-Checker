package PlagiarismChecker.utility;

import java.io.*;
import java.util.*;

public class SimilarityCalculator {

    static List<String> fileNames = new ArrayList<>();
    static List<Map<String, Integer>> documents = new ArrayList<>();
    static double[][] similarityMatrix;

    // STEP 1: Read all files and build vectors
    public static void calculate(String folderPath) {

        File folder = new File(folderPath);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));

        if (files == null || files.length == 0) {
            System.out.println("No text files found.");
            return;
        }

        fileNames.clear();
        documents.clear();

        for (File file : files) {
            try {
                StringBuilder content = new StringBuilder();
                BufferedReader br = new BufferedReader(new FileReader(file));
                String line;

                while ((line = br.readLine()) != null) {
                    content.append(line).append(" ");
                }
                br.close();

                List<String> tokens = TextTokenizer.tokenize(content.toString());
                Map<String, Integer> freqMap = FrequencyMapBuilder.buildFrequencyMap(tokens);

                fileNames.add(file.getName());
                documents.add(freqMap);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        computeMatrix();
    }

    // STEP 2: Compute similarity matrix
    private static void computeMatrix() {
        int n = documents.size();
        similarityMatrix = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                similarityMatrix[i][j] =
                        CosineSimilarity.compute(documents.get(i), documents.get(j));
            }
        }

        System.out.println("\n--- SIMILARITY MATRIX ---");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%.2f ", similarityMatrix[i][j]);
            }
            System.out.println();
        }
    }

    // STEP 3: EXPORT CSV + PLAGIARISM REPORT
    public static void exportReports() {
        exportCSV();
        exportPlagiarismReport();
    }

    private static void exportCSV() {
        try (PrintWriter pw = new PrintWriter("similarity_matrix.csv")) {

            pw.print(",");
            for (String name : fileNames) {
                pw.print(name + ",");
            }
            pw.println();

            for (int i = 0; i < similarityMatrix.length; i++) {
                pw.print(fileNames.get(i) + ",");
                for (int j = 0; j < similarityMatrix.length; j++) {
                    pw.print(String.format("%.2f", similarityMatrix[i][j]) + ",");
                }
                pw.println();
            }

            System.out.println("✅ similarity_matrix.csv generated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void exportPlagiarismReport() {
        try (PrintWriter pw = new PrintWriter("plagiarism_flags.txt")) {

            double threshold = 0.70;

            for (int i = 0; i < similarityMatrix.length; i++) {
                for (int j = i + 1; j < similarityMatrix.length; j++) {
                    if (similarityMatrix[i][j] >= threshold) {
                        pw.println(fileNames.get(i) + " & " + fileNames.get(j)
                                + " → HIGH PLAGIARISM ("
                                + String.format("%.2f", similarityMatrix[i][j] * 100) + "%)");
                    }
                }
            }

            System.out.println("✅ plagiarism_flags.txt generated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}