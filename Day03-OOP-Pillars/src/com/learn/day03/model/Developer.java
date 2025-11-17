package com.learn.day03.model;

public class Developer extends Employee {
    private int linesOfCodeWritten;

    public Developer(String name, double baseSalary, int linesOfCodeWritten) {
        super(name, baseSalary);
        this.linesOfCodeWritten = linesOfCodeWritten;
    }

    @Override
    public double calculateSalary() {
        // A fictional calculation for demonstration
        return super.baseSalary + (this.linesOfCodeWritten * 0.05);
    }
}
