package com.cognizant.javaexercises;

public class ThreadCreationExample {
    public static void main(String[] args) {
        Runnable taskA = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Thread A message " + i);
            }
        };

        Runnable taskB = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Thread B message " + i);
            }
        };

        Thread threadA = new Thread(taskA);
        Thread threadB = new Thread(taskB);
        threadA.start();
        threadB.start();
    }
}
