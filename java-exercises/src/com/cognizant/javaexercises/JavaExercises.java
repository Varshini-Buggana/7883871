package com.cognizant.javaexercises;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class JavaExercises {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Java Exercises Runner ===");

        helloWorld();
        dataTypeDemo();
        typeCastingExample();
        operatorPrecedenceExample();
        overloadedAddExamples();
        recordsExample();

        System.out.println();
        System.out.println("Some methods require interactive input or external setup.");
        System.out.println("Run specific methods from JavaExercises in your IDE or command line.");
        scanner.close();
    }

    public static void helloWorld() {
        System.out.println("Task 1: Hello World Program");
        System.out.println("Hello, World!");
        System.out.println();
    }

    public static void simpleCalculator(Scanner scanner) {
        System.out.println("Task 2: Simple Calculator");
        System.out.print("Enter first number: ");
        double a = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double b = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Choose operation: +, -, *, /");
        String op = scanner.nextLine();
        double result;
        switch (op) {
            case "+": result = a + b; break;
            case "-": result = a - b; break;
            case "*": result = a * b; break;
            case "/": result = b != 0 ? a / b : Double.NaN; break;
            default: result = Double.NaN;
        }
        System.out.println("Result: " + result);
        System.out.println();
    }

    public static void evenOddChecker(Scanner scanner) {
        System.out.println("Task 3: Even or Odd Checker");
        System.out.print("Enter an integer: ");
        int value = scanner.nextInt();
        System.out.println(value + " is " + (value % 2 == 0 ? "even" : "odd"));
        System.out.println();
    }

    public static void leapYearChecker(Scanner scanner) {
        System.out.println("Task 4: Leap Year Checker");
        System.out.print("Enter a year: ");
        int year = scanner.nextInt();
        boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        System.out.println(year + " is " + (leap ? "a leap year" : "not a leap year"));
        System.out.println();
    }

    public static void multiplicationTable(Scanner scanner) {
        System.out.println("Task 5: Multiplication Table");
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
        System.out.println();
    }

    public static void dataTypeDemo() {
        System.out.println("Task 6: Data Type Demonstration");
        int sampleInt = 42;
        float sampleFloat = 3.14f;
        double sampleDouble = 6.28;
        char sampleChar = 'A';
        boolean sampleBoolean = true;
        System.out.println("int: " + sampleInt);
        System.out.println("float: " + sampleFloat);
        System.out.println("double: " + sampleDouble);
        System.out.println("char: " + sampleChar);
        System.out.println("boolean: " + sampleBoolean);
        System.out.println();
    }

    public static void typeCastingExample() {
        System.out.println("Task 7: Type Casting Example");
        double doubleValue = 9.99;
        int castInt = (int) doubleValue;
        int intValue = 7;
        double castDouble = (double) intValue;
        System.out.println("Original double: " + doubleValue);
        System.out.println("Cast to int: " + castInt);
        System.out.println("Original int: " + intValue);
        System.out.println("Cast to double: " + castDouble);
        System.out.println();
    }

    public static void operatorPrecedenceExample() {
        System.out.println("Task 8: Operator Precedence");
        int result = 10 + 5 * 2;
        System.out.println("10 + 5 * 2 = " + result);
        System.out.println("Multiplication happens before addition, so it is 10 + (5*2) = 20.");
        System.out.println();
    }

    public static void gradeCalculator(Scanner scanner) {
        System.out.println("Task 9: Grade Calculator");
        System.out.print("Enter marks out of 100: ");
        int marks = scanner.nextInt();
        char grade;
        if (marks >= 90) grade = 'A';
        else if (marks >= 80) grade = 'B';
        else if (marks >= 70) grade = 'C';
        else if (marks >= 60) grade = 'D';
        else grade = 'F';
        System.out.println("Grade: " + grade);
        System.out.println();
    }

    public static void numberGuessingGame(Scanner scanner) {
        System.out.println("Task 10: Number Guessing Game");
        Random random = new Random();
        int target = random.nextInt(100) + 1;
        int guess = -1;
        while (guess != target) {
            System.out.print("Guess a number between 1 and 100: ");
            guess = scanner.nextInt();
            if (guess < target) System.out.println("Too low.");
            else if (guess > target) System.out.println("Too high.");
            else System.out.println("Correct! You guessed the number.");
        }
        System.out.println();
    }

    public static void factorialCalculator(Scanner scanner) {
        System.out.println("Task 11: Factorial Calculator");
        System.out.print("Enter a non-negative integer: ");
        int number = scanner.nextInt();
        long factorial = 1;
        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }
        System.out.println(number + "! = " + factorial);
        System.out.println();
    }

    public static void overloadedAddExamples() {
        System.out.println("Task 12: Method Overloading");
        System.out.println("add(2, 3) = " + add(2, 3));
        System.out.println("add(2.5, 3.5) = " + add(2.5, 3.5));
        System.out.println("add(1, 2, 3) = " + add(1, 2, 3));
        System.out.println();
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void recursiveFibonacci(Scanner scanner) {
        System.out.println("Task 13: Recursive Fibonacci");
        System.out.print("Enter a positive integer: ");
        int n = scanner.nextInt();
        System.out.println("Fibonacci(" + n + ") = " + fibonacci(n));
        System.out.println();
    }

    public static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void arraySumAndAverage(Scanner scanner) {
        System.out.println("Task 14: Array Sum and Average");
        System.out.print("Enter number of elements: ");
        int count = scanner.nextInt();
        double[] numbers = new double[count];
        double sum = 0;
        for (int i = 0; i < count; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = scanner.nextDouble();
            sum += numbers[i];
        }
        double average = count > 0 ? sum / count : 0;
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
        System.out.println();
    }

    public static void stringReversal(Scanner scanner) {
        System.out.println("Task 15: String Reversal");
        scanner.nextLine();
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        String reversed = new StringBuilder(input).reverse().toString();
        System.out.println("Reversed: " + reversed);
        System.out.println();
    }

    public static void palindromeChecker(Scanner scanner) {
        System.out.println("Task 16: Palindrome Checker");
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        String sanitized = input.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        String reversed = new StringBuilder(sanitized).reverse().toString();
        System.out.println(input + " is " + (sanitized.equals(reversed) ? "a palindrome" : "not a palindrome"));
        System.out.println();
    }

    public static void classAndObjectCreation() {
        System.out.println("Task 17: Class and Object Creation");
        Car car1 = new Car("Toyota", "Camry", 2024);
        Car car2 = new Car("Honda", "Civic", 2023);
        car1.displayDetails();
        car2.displayDetails();
        System.out.println();
    }

    public static void inheritanceExample() {
        System.out.println("Task 18: Inheritance Example");
        Animal generic = new Animal();
        Dog dog = new Dog();
        generic.makeSound();
        dog.makeSound();
        System.out.println();
    }

    public static void interfaceImplementation() {
        System.out.println("Task 19: Interface Implementation");
        Playable guitar = new Guitar();
        Playable piano = new Piano();
        guitar.play();
        piano.play();
        System.out.println();
    }

    public static void tryCatchExample(Scanner scanner) {
        System.out.println("Task 20: Try-Catch Example");
        System.out.print("Enter first integer: ");
        int a = scanner.nextInt();
        System.out.print("Enter second integer: ");
        int b = scanner.nextInt();
        try {
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException ex) {
            System.out.println("Error: Division by zero is not allowed.");
        }
        System.out.println();
    }

    public static void customExceptionExample(Scanner scanner) {
        System.out.println("Task 21: Custom Exception");
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        try {
            if (age < 18) throw new InvalidAgeException("Age must be at least 18.");
            System.out.println("Age is valid.");
        } catch (InvalidAgeException ex) {
            System.out.println("Custom exception: " + ex.getMessage());
        }
        System.out.println();
    }

    public static void fileWritingExample(Scanner scanner) {
        System.out.println("Task 22: File Writing");
        scanner.nextLine();
        System.out.print("Enter a string to save: ");
        String text = scanner.nextLine();
        Path outputPath = Path.of("output.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(outputPath)) {
            writer.write(text);
            System.out.println("Written to output.txt");
        } catch (IOException e) {
            System.err.println("I/O error: " + e.getMessage());
        }
        System.out.println();
    }

    public static void fileReadingExample() {
        System.out.println("Task 23: File Reading");
        Path outputPath = Path.of("output.txt");
        if (Files.exists(outputPath)) {
            try (BufferedReader reader = Files.newBufferedReader(outputPath)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            } catch (IOException e) {
                System.err.println("I/O error: " + e.getMessage());
            }
        } else {
            System.out.println("output.txt not found.");
        }
        System.out.println();
    }

    public static void arrayListExample(Scanner scanner) {
        System.out.println("Task 24: ArrayList Example");
        ArrayList<String> students = new ArrayList<>();
        scanner.nextLine();
        System.out.print("How many names do you want to add? ");
        int count = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < count; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            String name = scanner.nextLine();
            students.add(name);
        }
        System.out.println("Students: " + students);
        System.out.println();
    }

    public static void hashMapExample(Scanner scanner) {
        System.out.println("Task 25: HashMap Example");
        HashMap<Integer, String> map = new HashMap<>();
        scanner.nextLine();
        System.out.print("How many entries do you want to add? ");
        int count = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < count; i++) {
            System.out.print("Enter ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter name: ");
            String name = scanner.nextLine();
            map.put(id, name);
        }
        System.out.print("Enter an ID to search: ");
        int searchId = scanner.nextInt();
        String foundName = map.get(searchId);
        System.out.println(foundName != null ? "Name: " + foundName : "ID not found.");
        System.out.println();
    }

    public static void threadCreationExample() {
        System.out.println("Task 26: Thread Creation");
        Runnable task1 = () -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread 1 says hello " + i);
            }
        };
        Runnable task2 = () -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread 2 says hi " + i);
            }
        };
        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println();
    }

    public static void lambdaExpressionsExample() {
        System.out.println("Task 27: Lambda Expressions");
        List<String> items = new ArrayList<>(List.of("Banana", "Apple", "Orange", "Grape"));
        Collections.sort(items, (a, b) -> a.compareToIgnoreCase(b));
        System.out.println("Sorted list: " + items);
        System.out.println();
    }

    public static void streamApiExample() {
        System.out.println("Task 28: Stream API");
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> evens = numbers.stream()\n                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Even numbers: " + evens);
        System.out.println();
    }

    public static void recordsExample() {
        System.out.println("Task 29: Records");
        Person person1 = new Person("Alice", 28);
        Person person2 = new Person("Bob", 34);
        List<Person> people = List.of(person1, person2, new Person("Carol", 19));
        people.stream()
                .filter(p -> p.age() >= 21)
                .forEach(System.out::println);
        System.out.println();
    }

    public static void patternMatchingExample() {
        System.out.println("Task 30: Pattern Matching for switch");
        Object[] inputs = {42, "hello", 3.14, true};
        for (Object value : inputs) {
            switch (value) {
                case Integer i -> System.out.println("Integer: " + i);
                case String s -> System.out.println("String: " + s);
                case Double d -> System.out.println("Double: " + d);
                default -> System.out.println("Other type: " + value);
            }
        }
        System.out.println();
    }

    public static void basicJDBCConnection() {
        System.out.println("Task 31: Basic JDBC Connection");
        System.out.println("This example requires JDBC driver and database setup.");
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "password";
        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ": " + rs.getString("name"));
            }
        } catch (SQLException ex) {
            System.err.println("JDBC error: " + ex.getMessage());
        }
        System.out.println();
    }

    public static void insertUpdateJDBC() {
        System.out.println("Task 32: Insert and Update Operations in JDBC");
        System.out.println("This example shows a StudentDAO using PreparedStatement.");
        System.out.println();
    }

    public static void transactionHandlingJDBC() {
        System.out.println("Task 33: Transaction Handling in JDBC");
        System.out.println("This example outlines debit/credit transfer using transactions.");
        System.out.println();
    }

    public static void httpClientExample() {
        System.out.println("Task 36: HTTP Client API");
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.github.com/"))
                .GET()
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("Status: " + response.statusCode());
            System.out.println("Body snippet: " + response.body().substring(0, Math.min(200, response.body().length())));
        } catch (IOException | InterruptedException e) {
            System.err.println("HTTP error: " + e.getMessage());
        }
        System.out.println();
    }

    public static void reflectionExample() {
        System.out.println("Task 39: Reflection in Java");
        try {
            Class<?> clazz = Class.forName("com.cognizant.javaexercises.JavaExercises$");
        } catch (ClassNotFoundException ex) {
            System.out.println("Loaded class reflection example: " + JavaExercises.class.getName());
        }
        System.out.println("Available methods:");
        for (var method : JavaExercises.class.getDeclaredMethods()) {
            System.out.println(method.getName());
        }
        System.out.println();
    }

    public static void virtualThreadsExample() {
        System.out.println("Task 40: Virtual Threads");
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            Thread vt = Thread.startVirtualThread(() -> System.out.println("Virtual thread running."));
            threads.add(vt);
        }
        threads.forEach(t -> {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        System.out.println();
    }

    public static void executorCallableExample() {
        System.out.println("Task 41: Executor Service and Callable");
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Callable<String>> tasks = List.of(
                () -> "Task A result",
                () -> "Task B result",
                () -> "Task C result"
        );
        try {
            List<Future<String>> futures = executor.invokeAll(tasks);
            for (Future<String> future : futures) {
                System.out.println(future.get());
            }
        } catch (InterruptedException | ExecutionException e) {
            System.err.println("Executor error: " + e.getMessage());
        } finally {
            executor.shutdown();
        }
        System.out.println();
    }

    public static void fileWriteReadExample(Scanner scanner) {
        fileWritingExample(scanner);
        fileReadingExample();
    }

    public static class Car {
        private final String make;
        private final String model;
        private final int year;

        public Car(String make, String model, int year) {
            this.make = make;
            this.model = model;
            this.year = year;
        }

        public void displayDetails() {
            System.out.println("Car: " + make + " " + model + " (" + year + ")");
        }
    }

    public static class Animal {
        public void makeSound() {
            System.out.println("Animal makes a sound.");
        }
    }

    public static class Dog extends Animal {
        @Override
        public void makeSound() {
            System.out.println("Bark");
        }
    }

    public interface Playable {
        void play();
    }

    public static class Guitar implements Playable {
        public void play() {
            System.out.println("Guitar is playing a melody.");
        }
    }

    public static class Piano implements Playable {
        public void play() {
            System.out.println("Piano is playing a tune.");
        }
    }

    public static class InvalidAgeException extends Exception {
        public InvalidAgeException(String message) {
            super(message);
        }
    }

    public record Person(String name, int age) {
    }
}
