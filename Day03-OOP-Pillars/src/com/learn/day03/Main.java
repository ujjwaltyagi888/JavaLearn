package com.learn.day03;

import com.learn.day03.model.*;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("--- Day 3: OOP Pillars Demo ---");

        // 1. Encapsulation Demo
        System.out.println("\n1. Encapsulation Demo:");
        BankAccount account = new BankAccount(1000);
        System.out.println("Initial balance: " + account.getBalance());
        account.deposit(500);
        System.out.println("Balance after deposit: " + account.getBalance());
        account.withdraw(200);
        System.out.println("Balance after withdrawal: " + account.getBalance());
        account.withdraw(2000); // Invalid withdrawal

        // 2. Abstraction and Polymorphism Demo
        System.out.println("\n2. Abstraction and Polymorphism Demo:");
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(5.0));
        shapes.add(new Rectangle(4.0, 6.0));

        for (Shape shape : shapes) {
            // The correct getArea() is called at runtime for each object
            System.out.println("Area of " + shape.getClass().getSimpleName() + ": " + shape.getArea());
        }

        // 3. Inheritance and Method Overriding Demo
        System.out.println("\n3. Inheritance and Method Overriding Demo:");
        // Employee base = new Employee("Base", 50000); // Cannot instantiate abstract class
        Manager manager = new Manager("Alice", 80000, 15000);
        Developer developer = new Developer("Bob", 60000, 12000);

        System.out.println("Manager's Salary: " + manager.calculateSalary());
        System.out.println("Developer's Salary: " + developer.calculateSalary());

        // Polymorphism with the employee hierarchy
        Employee emp1 = manager;
        Employee emp2 = developer;
        System.out.println("Polymorphic call for Manager: " + emp1.calculateSalary());
        System.out.println("Polymorphic call for Developer: " + emp2.calculateSalary());
    }
}
