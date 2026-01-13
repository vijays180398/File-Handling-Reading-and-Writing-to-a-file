
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileProcessor {

    public static void main(String[] args) {

        String inputFile = "input.txt";
        String outputFile = "output.txt";

        int lineCount = 0;
        int wordCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             FileWriter writer = new FileWriter(outputFile)) {

            String line;

            while ((line = br.readLine()) != null) {
                lineCount++;

                if (!line.trim().isEmpty()) {
                    String[] words = line.trim().split("\\s+");
                    wordCount += words.length;
                }
            }

            writer.write("File Processing Result\n");
            writer.write("----------------------\n");
            writer.write("Total Lines: " + lineCount + "\n");
            writer.write("Total Words: " + wordCount + "\n");

            System.out.println("File processed successfully.");

        } catch (IOException e) {
            System.out.println("Error while processing the file: " + e.getMessage());
        }
    }
}

