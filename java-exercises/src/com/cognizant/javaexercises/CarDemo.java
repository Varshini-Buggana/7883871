package com.cognizant.javaexercises;

public class CarDemo {
    public static void main(String[] args) {
        Car car1 = new Car("Toyota", "Camry", 2022);
        Car car2 = new Car("Honda", "Civic", 2023);
        car1.displayDetails();
        car2.displayDetails();
    }
}

class Car {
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
