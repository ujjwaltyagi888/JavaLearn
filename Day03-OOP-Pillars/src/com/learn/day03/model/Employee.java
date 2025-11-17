package com.learn.day03.model;

public abstract class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    // Abstract method - must be implemented by subclasses
    public abstract double calculateSalary();
}
