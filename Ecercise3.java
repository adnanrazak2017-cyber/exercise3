package exercises;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Ecercise3 {

    public static void main(String[] args) {

        File inputFile = new File("students.txt");

        try (
            Scanner scanner = new Scanner(inputFile);
            PrintWriter writer = new PrintWriter("grades_report.txt")
        ) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                Scanner lineScanner = new Scanner(line);

                try {
                    String name = lineScanner.next();
                    int score1 = Integer.parseInt(lineScanner.next());
                    int score2 = Integer.parseInt(lineScanner.next());
                    int score3 = Integer.parseInt(lineScanner.next());

                    double average = (score1 + score2 + score3) / 3.0;
                    String formattedAvg = String.format("%.2f", average); // Round to 2 decimals

                    // Build output line
                    String output;
                    if (average < 60) {
                        output = "Student: " + name + " | Average: " + formattedAvg + " | Warning";
                    } else {
                        output = "Student: " + name + " | Average: " + formattedAvg;
                    }

                    // Write to file and print to console
                    writer.println(output);
                    System.out.println(output);

                } catch (NumberFormatException e) {
                    System.out.println("Invalid data, skipping line: " + line);
                } finally {
                    lineScanner.close();
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("students.txt file not found.");
        }

        System.out.println("Processing Complete");
    }
}
