package com.cognizant.javaexercises;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileReadExample {
    public static void main(String[] args) {
        Path path = Path.of("output.txt");
        try {
            List<String> lines = Files.readAllLines(path);
            System.out.println("Contents of output.txt:");
            for (String line : lines) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Failed to read file: " + e.getMessage());
        }
    }
}
