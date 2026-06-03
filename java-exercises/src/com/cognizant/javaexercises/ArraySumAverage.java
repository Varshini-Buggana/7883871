package com.cognizant.javaexercises;

import java.util.Scanner;

public class ArraySumAverage {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter number of elements: ");
            int count = scanner.nextInt();
            double[] values = new double[count];
            double sum = 0;
            for (int i = 0; i < count; i++) {
                System.out.print("Enter element " + (i + 1) + ": ");
                values[i] = scanner.nextDouble();
                sum += values[i];
            }
            double average = count > 0 ? sum / count : 0;
            System.out.println("Sum: " + sum);
            System.out.println("Average: " + average);
        }
    }
}
