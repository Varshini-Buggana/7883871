package com.cognizant.javaexercises;

import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String input = scanner.nextLine();
            String cleaned = input.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
            String reversed = new StringBuilder(cleaned).reverse().toString();
            System.out.println(input + " is " + (cleaned.equals(reversed) ? "a palindrome." : "not a palindrome."));
        }
    }
}
