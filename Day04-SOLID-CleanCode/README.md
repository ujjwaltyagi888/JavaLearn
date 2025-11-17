# Day 4: SOLID Principles & Clean Code

This section covers the five SOLID principles of object-oriented design and the important concept of choosing composition over inheritance. These are critical topics for writing maintainable, scalable, and robust software.

---

### 1. The S.O.L.I.D. Principles

SOLID is a mnemonic acronym for five design principles intended to make software designs more understandable, flexible, and maintainable.

**a) S – Single Responsibility Principle (SRP)**
*   **Core Idea**: A class should have only one reason to change.
*   **In other words**: A class should have only one job or responsibility. If a class does more than one thing (e.g., handles business logic, database persistence, and sending emails), it violates SRP.
*   **Why it's important**: It improves readability, makes the code easier to maintain, and reduces the risk of breaking unrelated functionality when making changes.
*   **Example**: A `UserService` that handles user registration should not also be responsible for sending a welcome email. Email sending should be delegated to a separate `EmailService`.

**b) O – Open/Closed Principle (OCP)**
*   **Core Idea**: Software entities (classes, modules, functions) should be open for extension, but closed for modification.
*   **In other words**: You should be able to add new functionality without changing existing code.
*   **How to achieve it**: Using abstraction (interfaces, abstract classes) and polymorphism. Instead of adding new `if/else` statements to existing classes, you create new classes that implement a common interface.
*   **Example**: A `PaymentProcessor` class shouldn't have a large `if/else` block for different payment types (`if (type == "Credit") ... else if (type == "PayPal") ...`). Instead, you can have a `PaymentMethod` interface and create `CreditCardPayment` and `PayPalPayment` classes. To add a new payment method, you just create a new class; the `PaymentProcessor` remains unchanged.

**c) L – Liskov Substitution Principle (LSP)**
*   **Core Idea**: Subtypes must be substitutable for their base types.
*   **In other words**: If you have a `Bird` class and a `Penguin` class that extends `Bird`, you should be able to use a `Penguin` object anywhere you expect a `Bird` object without causing errors. If the `Bird` class has a `fly()` method, the `Penguin` class creates a problem, as penguins can't fly. This would violate LSP.
*   **Why it's important**: It ensures that inheritance hierarchies are correct and that polymorphism works as expected without leading to unexpected behavior.

**d) I – Interface Segregation Principle (ISP)**
*   **Core Idea**: No client should be forced to depend on methods it does not use.
*   **In other words**: It's better to have many small, specific interfaces than one large, general-purpose interface.
*   **"God interfaces" are bad**: An interface with too many methods forces implementing classes to provide empty implementations for methods they don't need, which is a sign of a poor design.
*   **Example**: Instead of a single `Worker` interface with `work()`, `eat()`, and `sleep()`, it might be better to have `Workable` and `Feedable` interfaces. A `HumanWorker` can implement both, while a `RobotWorker` might only implement `Workable`.

**e) D – Dependency Inversion Principle (DIP)**
*   **Core Idea**:
    1.  High-level modules should not depend on low-level modules. Both should depend on abstractions.
    2.  Abstractions should not depend on details. Details should depend on abstractions.
*   **In other words**: Don't let your high-level business logic classes (e.g., `ReportGenerator`) directly depend on low-level implementation classes (e.g., `MySqlDatabase`). Instead, both should depend on an abstraction, like a `Database` interface. This allows you to easily swap the `MySqlDatabase` for a `PostgresDatabase` without changing the `ReportGenerator`.
*   **This is the core idea behind Dependency Injection (DI)** and Inversion of Control (IoC) containers like Spring.

---

### 2. Composition Over Inheritance

This is a common design principle that is often discussed in interviews.

*   **Inheritance ("is-a" relationship)**: Creates a tight coupling between the parent and child classes. Changes in the parent class can easily break the child class. It's also less flexible, as you can only inherit from one class in Java.

*   **Composition ("has-a" relationship)**: Involves creating objects by composing other objects. A class "has an" instance of another class and delegates tasks to it.
    *   **Example**: Instead of a `Car` *extending* an `Engine`, a `Car` *has an* `Engine`. The `Car` class holds an instance of the `Engine` class.

**Why favor Composition over Inheritance?**
1.  **Flexibility**: You can change the composed object at runtime. For example, a `Car` could switch from a `GasolineEngine` to an `ElectricEngine` if both implement an `Engine` interface. This is impossible with inheritance.
2.  **Reduces Coupling**: The classes are less dependent on each other's implementation details.
3.  **Avoids Fragile Base Class Problem**: It avoids the issue where changes to a base class can have unintended and far-reaching consequences in its subclasses.
4.  **Better for Modeling**: Not everything fits the "is-a" model perfectly. A `Bird` and `Plane` can both fly, so they could both be composed with a `Flyable` behavior, but a `Plane` is not a `Bird`.

**When is Inheritance okay?**
Inheritance is still a powerful tool when used correctly for true "is-a" relationships, especially within the same domain and when you want to leverage polymorphism with a clear, stable base class.
