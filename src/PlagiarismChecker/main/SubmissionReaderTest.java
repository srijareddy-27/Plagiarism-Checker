package PlagiarismChecker.main;

import java.io.*;

public class SubmissionReaderTest {
    public static void main(String[] args) {
        File folder = new File("Submissions");

        if (!folder.exists()) {
            System.out.println("Folder not found!");
            return;
        }

        System.out.println("Folder found: " + folder.getAbsolutePath());
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));

        if (files == null || files.length == 0) {
            System.out.println("No .txt files found inside submission folder.");
            return;
        }

        System.out.println("\nFiles Found:");
        for (File file : files) {
            System.out.println("→ " + file.getName());
        }

        System.out.println("\n--- Reading Each File ---");
        for (File file : files) {
            System.out.println("\n\n*** File: " + file.getName() + " ***");
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}