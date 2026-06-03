package com.cognizant.javaexercises;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HashMapExample {
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>();
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter student ID and name (blank name to stop):");
            while (true) {
                System.out.print("ID: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Name: ");
                String name = scanner.nextLine();
                if (name.isBlank()) {
                    break;
                }
                students.put(id, name);
            }
            System.out.print("Enter an ID to look up: ");
            int lookupId = scanner.nextInt();
            String result = students.get(lookupId);
            if (result != null) {
                System.out.println("Student: " + result);
            } else {
                System.out.println("No student found with ID " + lookupId);
            }
        }
    }
}
