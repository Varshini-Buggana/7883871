package com.cognizant.javaexercises;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class FileWriteExample {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter text to write to output.txt: ");
            String text = scanner.nextLine();
            Path path = Path.of("output.txt");
            Files.writeString(path, text + System.lineSeparator());
            System.out.println("Text written to output.txt");
        } catch (IOException e) {
            System.err.println("Failed to write file: " + e.getMessage());
        }
    }
}
