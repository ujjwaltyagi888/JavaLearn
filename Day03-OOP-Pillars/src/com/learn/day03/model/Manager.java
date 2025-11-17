package com.learn.day03.model;

public class Manager extends Employee {
    private double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        // Call the parent class constructor
        super(name, baseSalary);
        this.bonus = bonus;
    }

    // Override the abstract method from the parent
    @Override
    public double calculateSalary() {
        // Use the parent's field and add the bonus
        return super.baseSalary + this.bonus;
    }
}
