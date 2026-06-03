package com.cognizant.javaexercises;

import java.lang.reflect.Method;

public class VirtualThreadsExample {
    public static void main(String[] args) {
        try {
            Method startVirtualThread = Thread.class.getMethod("startVirtualThread", Runnable.class);
            for (int i = 0; i < 10; i++) {
                int index = i;
                Runnable task = () -> System.out.println("Virtual thread task " + index);
                startVirtualThread.invoke(null, task);
            }
        } catch (NoSuchMethodException e) {
            System.out.println("Virtual threads are not available in this Java version.");
        } catch (Exception e) {
            System.err.println("Error starting virtual threads: " + e.getMessage());
        }
    }
}
