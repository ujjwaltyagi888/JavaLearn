package com.learn.day06.set;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class EqualsHashContractDemo {

    public static void main(String[] args) {
        System.out.println("--- Demonstrating Mutable Keys in a HashSet ---");

        Set<MutablePerson> personSet = new HashSet<>();
        MutablePerson person = new MutablePerson("Alice");

        System.out.println("Adding 'Alice' to the set...");
        personSet.add(person);
        System.out.println("Set contains 'Alice': " + personSet.contains(person)); // true

        System.out.println("\nModifying the person's name to 'Bob'...");
        person.setName("Bob");

        System.out.println("Set contains the person object now: " + personSet.contains(person)); // false
        System.out.println("Why? The object's hashCode has changed, so the set looks in the wrong bucket and can't find it.");
        System.out.println("The set's current state: " + personSet); // The object is still in there!
    }
}

class MutablePerson {
    private String name;

    public MutablePerson(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MutablePerson that = (MutablePerson) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "MutablePerson{name='" + name + "'}";
    }
}
