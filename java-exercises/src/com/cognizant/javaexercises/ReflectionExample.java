package com.cognizant.javaexercises;

import java.lang.reflect.Method;

public class ReflectionExample {
    public static void main(String[] args) {
        try {
            Class<?> clazz = Class.forName("com.cognizant.javaexercises.ReflectionExample");
            System.out.println("Class: " + clazz.getName());
            Method[] methods = clazz.getDeclaredMethods();
            for (Method method : methods) {
                System.out.println("Method: " + method.getName());
            }
            Method greetMethod = clazz.getDeclaredMethod("greet", String.class);
            Object result = greetMethod.invoke(new ReflectionExample(), "world");
            System.out.println(result);
        } catch (Exception e) {
            System.err.println("Reflection error: " + e.getMessage());
        }
    }

    public String greet(String name) {
        return "Hello, " + name + "!";
    }
}
