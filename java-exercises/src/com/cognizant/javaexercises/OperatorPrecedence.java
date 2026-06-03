package com.cognizant.javaexercises;

public class OperatorPrecedence {
    public static void main(String[] args) {
        int result = 10 + 5 * 2;
        System.out.println("10 + 5 * 2 = " + result);
        System.out.println("Explanation: multiplication happens before addition, so it is 10 + (5 * 2) = 20.");
    }
}
