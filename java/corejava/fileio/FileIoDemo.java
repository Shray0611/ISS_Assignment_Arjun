package corejava.fileio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileIoDemo {
    private static final String FILE_PATH = ".//sample.txt";

    public static void writeFile(String content, boolean append) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, append))) {
            writer.write(content);
            writer.newLine();
            System.out.println("Successfully wrote to " + FILE_PATH);
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    public static void readFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            System.out.println("\nReading from " + FILE_PATH + ":");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        writeFile("Line 1: Hello Core Java File I/O", false); // overwrite
        writeFile("Line 2: Appending more text.", true);       // append
        readFile();
    }
}