package com.cognizant.javaexercises;

import java.util.Scanner;

public class EvenOddChecker {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            int value = scanner.nextInt();
            String result = (value % 2 == 0) ? "even" : "odd";
            System.out.println(value + " is " + result + ".");
        }
    }
}
