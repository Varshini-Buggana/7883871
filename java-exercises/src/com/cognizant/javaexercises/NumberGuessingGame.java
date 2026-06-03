package com.cognizant.javaexercises;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Random random = new Random();
        int target = random.nextInt(100) + 1;
        try (Scanner scanner = new Scanner(System.in)) {
            int guess = -1;
            while (guess != target) {
                System.out.print("Guess a number between 1 and 100: ");
                guess = scanner.nextInt();
                if (guess < target) {
                    System.out.println("Too low.");
                } else if (guess > target) {
                    System.out.println("Too high.");
                } else {
                    System.out.println("Correct!");
                }
            }
        }
    }
}
