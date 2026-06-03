package com.cognizant.javaexercises;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter first number: ");
            double a = scanner.nextDouble();
            System.out.print("Enter second number: ");
            double b = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Choose operation (+, -, *, /): ");
            String op = scanner.nextLine();
            double result;
            switch (op) {
                case "+": result = a + b; break;
                case "-": result = a - b; break;
                case "*": result = a * b; break;
                case "/": result = b != 0 ? a / b : Double.NaN; break;
                default: result = Double.NaN; break;
            }
            System.out.println("Result: " + result);
        }
    }
}
