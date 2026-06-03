package com.cognizant.javaexercises;

public class TypeCastingExample {
    public static void main(String[] args) {
        double decimalValue = 7.89;
        int intValue = (int) decimalValue;
        System.out.println("Original double: " + decimalValue);
        System.out.println("Cast to int: " + intValue);

        int wholeNumber = 15;
        double convertedDouble = wholeNumber;
        System.out.println("Original int: " + wholeNumber);
        System.out.println("Cast to double: " + convertedDouble);
    }
}
