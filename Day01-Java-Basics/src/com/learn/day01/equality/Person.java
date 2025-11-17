package com.learn.day01.equality;

import java.util.Objects;

public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    // Overriding .equals() for logical equality
    @Override
    public boolean equals(Object o) {
        // 1. Self check
        if (this == o) return true;
        // 2. Null check and class check
        if (o == null || getClass() != o.getClass()) return false;
        // 3. Cast and state comparison
        Person person = (Person) o;
        return age == person.age &&
               Objects.equals(name, person.name);
    }

    // Overriding hashCode() because we overrode equals()
    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
