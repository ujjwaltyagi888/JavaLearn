# Day 3: OOP Pillars - Exercises

These exercises are designed to give you hands-on practice with the core principles of OOP.

---

### Exercise 1: Encapsulation

**Task**: Create a `BankAccount` class that properly encapsulates its data.

1.  Create a `BankAccount` class with a `private` field `balance` of type `double`.
2.  Provide a `public` constructor that initializes the balance (ensure the initial balance is not negative).
3.  Provide a `public` method `getBalance()` to view the balance.
4.  Provide a `public` method `deposit(double amount)` that adds money to the account. Ensure the deposit amount is positive.
5.  Provide a `public` method `withdraw(double amount)` that subtracts money. Ensure the withdrawal amount is positive and does not exceed the current balance.
6.  In a `main` method, create a `BankAccount`, perform some valid and invalid deposits/withdrawals, and print the balance to verify that your encapsulation works.

**Goal**: Understand how to protect an object's state and enforce business rules using encapsulation.

---

### Exercise 2: Abstraction and Polymorphism

**Task**: Model a system for different shapes that can calculate their area.

1.  Create an `interface` named `Shape` with a single abstract method: `double getArea()`.
2.  Create two concrete classes, `Circle` and `Rectangle`, that `implement` the `Shape` interface.
    *   `Circle` should have a `radius` field and implement `getArea()` using the formula `PI * radius * radius`.
    *   `Rectangle` should have `width` and `height` fields and implement `getArea()` as `width * height`.
3.  In a `main` method, create a `List<Shape>`.
4.  Add instances of both `Circle` and `Rectangle` to the list.
5.  Iterate over the list and print the area of each shape. Notice how you can treat both objects as `Shape`s, demonstrating polymorphism.

**Goal**: Use interfaces to achieve abstraction and see polymorphism in action.

---

### Exercise 3: Inheritance and Method Overriding

**Task**: Create a simple hierarchy of employees.

1.  Create a base class `Employee` with fields like `name` and `baseSalary`. Include a method `double calculateSalary()` that just returns the `baseSalary`.
2.  Create a subclass `Manager` that `extends` `Employee`.
    *   Add a `bonus` field to the `Manager` class.
    *   **Override** the `calculateSalary()` method to return `baseSalary + bonus`.
3.  Create another subclass `Developer` that `extends` `Employee`.
    *   Add a field for `linesOfCodeWritten`.
    *   **Override** `calculateSalary()` to return `baseSalary + (linesOfCodeWritten * 0.01)`.
4.  In `main`, create instances of `Employee`, `Manager`, and `Developer` and print out their calculated salaries to see the overridden methods at work.

**Goal**: Practice inheritance, using `super` to call parent constructors, and overriding methods for specialized behavior.

---

### Exercise 4: Abstract Class

**Task**: Refactor the previous exercise to use an abstract class.

1.  Convert the `Employee` class from Exercise 3 into an `abstract` class.
2.  Make the `calculateSalary()` method in the `Employee` class `abstract`. This forces all concrete subclasses to provide an implementation.
3.  Observe what happens. You should no longer be able to create an instance of `Employee` directly (`new Employee(...)` should now be a compilation error).
4.  Your `Manager` and `Developer` classes should still work correctly as they provide the required implementation.

**Goal**: Understand the purpose of an abstract class and abstract methods for enforcing a contract on subclasses while still allowing for shared fields or methods.
