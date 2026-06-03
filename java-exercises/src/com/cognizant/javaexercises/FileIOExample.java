package com.cognizant.javaexercises;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileIOExample {
    public static void main(String[] args) {
        Path path = Path.of("sample.txt");
        String content = "Hello from FileIOExample!\n";

        try {
            Files.writeString(path, content);
            String readContent = Files.readString(path);
            System.out.println("Read content:");
            System.out.println(readContent);
        } catch (IOException e) {
            System.err.println("I/O error: " + e.getMessage());
        }
    }
}
