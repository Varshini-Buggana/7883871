package com.cognizant.javaexercises;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter student names (blank line to finish):");
            while (true) {
                String name = scanner.nextLine();
                if (name.isBlank()) {
                    break;
                }
                students.add(name);
            }
        }
        System.out.println("Student names:");
        for (String student : students) {
            System.out.println(student);
        }
    }
}
