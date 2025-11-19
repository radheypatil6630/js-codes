import java.io.*;
import java.util.*;

public class TextFileAnalysis {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java TextFileAnalysis <filename>");
            System.exit(1);
        }

        String filename = args[0];
        int vowelCount = 0;
        int wordCount = 0;
        int aCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Count vowels
                for (char c : line.toLowerCase().toCharArray()) {
                    if ("aeiou".indexOf(c) != -1) {
                        vowelCount++;
                    }
                    if (c == 'a') {
                        aCount++;
                    }
                }

                // Count words
                String[] words = line.split("\\s+");
                wordCount += words.length;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Number of vowels: " + vowelCount);
        System.out.println("Number of words: " + wordCount);
        System.out.println("Number of times 'a' occurred: " + aCount);
    }
}
