package edu.neu.mgen;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class FinalExam {

    private static final String FILE_NAME = "myFile.txt";
    private static final String NEW_TEXT = "A new string";

    public static void main(String[] args) {
        File file = locateFile();
        boolean alreadyHasNewText = false;

        
        try (BufferedReader reader = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                if (line.equals(NEW_TEXT)) {
                    alreadyHasNewText = true;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: file not found - " + e.getMessage());
            return;
        } catch (IOException e) {
            System.out.println("Error while reading the file: " + e.getMessage());
            return;
        }

        
        if (alreadyHasNewText) {
            return;
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, StandardCharsets.UTF_8, true))) {
            if (file.length() > 0) {
                writer.newLine();
            }
            writer.write(NEW_TEXT);
            System.out.println(NEW_TEXT);
        } catch (IOException e) {
            System.out.println("Error while writing to the file: " + e.getMessage());
        }
    }

    
    private static File locateFile() {
        return new File("C:\\Users\\shrin\\java_projects\\myproject\\src\\main\\java\\edu\\neu\\mgen", FILE_NAME);
    }
}
