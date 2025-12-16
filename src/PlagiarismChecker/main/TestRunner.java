package PlagiarismChecker.main;

import java.io.BufferedReader;
import PlagiarismChecker.Exception.UnreadableFileException;
import java.io.File;
import java.io.FileReader;
import java.util.List;
import java.util.Map;

import PlagiarismChecker.utility.TextTokenizer;
import PlagiarismChecker.utility.FrequencyMapBuilder;

public class TestRunner {

    public static void main(String[] args) {

        //  Replace with your Submissions folder absolute path
    	File folder = new File("C:\\Users\\DELL\\Desktop\\sts-4.32.0.RELEASE\\PlagiarismChecker\\Submissions");
    	
    	System.out.println("Java is looking for folder at:");
    	System.out.println(folder.getAbsolutePath());


        if (!folder.exists()) {
            System.out.println("Folder not found!");
            return;
        }

        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));

        if (files == null || files.length == 0) {
            System.out.println("No txt files found.");
            return;
        }

        for (File file : files) {
            System.out.println("\n--- FILE: " + file.getName() + " ---");

            StringBuilder content = new StringBuilder();

            try (BufferedReader br = new BufferedReader(new FileReader(file))) {

                String line;
                while ((line = br.readLine()) != null) {
                    content.append(line).append(" ");
                }

                // 1. Tokenize
                List<String> tokens = TextTokenizer.tokenize(content.toString());
                System.out.println("Tokens: " + tokens);

                // 2. Frequency Map
                Map<String, Integer> freq = FrequencyMapBuilder.buildFrequencyMap(tokens);
                System.out.println("Frequency Map: " + freq);

            } 
            catch (Exception e) {
                try {
                    throw new UnreadableFileException(
                        "Unable to read the file: " + file.getName()
                    );
                } catch (UnreadableFileException ex) {
                    System.out.println(ex.getMessage());
                }
            }

        }
    }
}