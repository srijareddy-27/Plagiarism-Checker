package PlagiarismChecker.main;

import java.util.Scanner;
import PlagiarismChecker.utility.SimilarityCalculator;

public class PlagiarismCheckerMain {

    static String directoryPath = "Submissions";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== PLAGIARISM CHECKER =====");
            System.out.println("1. Add Directory");
            System.out.println("2. Compute Similarity");
            System.out.println("3. Export Report");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                System.out.println("Directory set to: " + directoryPath);
                break;

            case 2:
                System.out.println("Computing similarity...");
                SimilarityCalculator.calculate(directoryPath);
                break;

            case 3:
                System.out.println("Exporting reports...");
                SimilarityCalculator.exportReports();
                break;

            case 4:
                System.out.println("Program exited.");
                System.exit(0);

            default:
                System.out.println("Invalid choice.");
            }
        }
    }
}