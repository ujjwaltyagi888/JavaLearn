package com.learn.day01.immutability;

import java.util.Date;

/**
 * A truly immutable class.
 */
public final class ImmutablePerson { // Class is final

    // Fields are private and final
    private final String name;
    private final int age;
    private final Date dob; // Date is a mutable object

    public ImmutablePerson(String name, int age, Date dob) {
        this.name = name;
        this.age = age;
        // Perform a defensive copy of the mutable Date object
        this.dob = new Date(dob.getTime());
    }

    // No setter methods are provided

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    /**
     * Returns a defensive copy of the dob field to prevent modification
     * of the internal state.
     */
    public Date getDob() {
        // Return a copy, not the original reference
        return new Date(dob.getTime());
    }

    @Override
    public String toString() {
        return "ImmutablePerson{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", dob=" + dob +
                '}';
    }
}
