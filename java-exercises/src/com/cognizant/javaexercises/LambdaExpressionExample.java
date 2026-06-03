package com.cognizant.javaexercises;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LambdaExpressionExample {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Maria");
        names.add("John");
        names.add("Zara");
        names.add("Alex");

        Collections.sort(names, (a, b) -> a.compareToIgnoreCase(b));
        System.out.println("Sorted names: " + names);
    }
}
