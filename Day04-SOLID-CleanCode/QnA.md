# Day 4: SOLID and Clean Code - Q&A

This section contains common interview questions about the SOLID principles and related clean code concepts.

---

### SOLID Principles

**Q1: What does SOLID stand for, and can you briefly explain each principle?**

**A:** SOLID is an acronym for five design principles:
*   **S - Single Responsibility Principle**: A class should have only one reason to change, meaning it should have only one job.
*   **O - Open/Closed Principle**: Software entities should be open for extension but closed for modification. You should be able to add new features without changing existing code.
*   **L - Liskov Substitution Principle**: Subtypes must be substitutable for their base types without altering the correctness of the program.
*   **I - Interface Segregation Principle**: Clients should not be forced to depend on interfaces they do not use. Prefer smaller, specific interfaces over one large one.
*   **D - Dependency Inversion Principle**: High-level modules should not depend on low-level modules; both should depend on abstractions.

**Q2: Give an example of a violation of the Single Responsibility Principle.**

**A:** A `UserService` class that not only manages user creation and updates but also contains logic to generate a PDF report of user activity and send it as an email. This class has three responsibilities: user management, report generation, and email notification. A change in the email sending logic would require a change in the `UserService` class, which is risky. The correct design would be to have separate `UserReportService` and `EmailService` classes.

**Q3: How does using interfaces help with the Open/Closed Principle?**

**A:** Interfaces allow you to be "open for extension" by defining a contract that new classes can implement. Your existing code, which is "closed for modification," can work with any class that adheres to the interface. For example, a `Calculator` that operates on a `Shape` interface can calculate the area of any new shape (e.g., `Triangle`, `Hexagon`) without any changes to the `Calculator` itself, as long as the new shapes implement the `Shape` interface.

**Q4: Can you explain the Liskov Substitution Principle with the classic Rectangle/Square example?**

**A:** Imagine you have a `Rectangle` class with `setWidth` and `setHeight` methods. If you create a `Square` class that inherits from `Rectangle`, you have a problem. To maintain the "squareness," if you call `setWidth(10)`, you must also internally set the height to 10. This changes the behavior of the parent's `setHeight` method in an unexpected way. A piece of code expecting a `Rectangle` might set the width and height independently, but with a `Square` object, setting one dimension would unexpectedly alter the other. This violates LSP because the `Square` is not a perfect substitute for a `Rectangle`.

**Q5: Why is the Interface Segregation Principle important?**

**A:** It prevents "fat" or "polluted" interfaces. If you have a large interface, implementing classes are forced to implement methods they don't need, often with empty or exception-throwing bodies. This is a code smell. By segregating the interface into smaller, role-based interfaces, classes only need to implement the methods that are relevant to them, leading to a cleaner, more decoupled design.

**Q6: What is Dependency Inversion, and how does it relate to Dependency Injection?**

**A:**
*   **Dependency Inversion** is the **principle**. It states that high-level modules should depend on abstractions, not on concrete low-level modules.
*   **Dependency Injection** is a **pattern** and a common way to implement this principle. Instead of a class creating its own dependencies (e.g., `new MySqlDatabase()`), the dependencies are "injected" from an external source (like a framework or a factory). This external source is responsible for creating the concrete object and passing it to the class, which only knows about the abstraction (e.g., the `Database` interface).

---

### Composition vs. Inheritance

**Q7: What is the "Fragile Base Class" problem, and how does composition help solve it?**

**A:** The Fragile Base Class problem occurs in inheritance hierarchies. If a change is made to a base class, even a seemingly safe one, it can unexpectedly break its subclasses. For example, if a base class method is modified to call another method in the same class, it might break a subclass that overrode the second method with different assumptions. **Composition** solves this by favoring a "has-a" relationship. Since the containing class only interacts with the composed object through its public interface, it is not affected by internal implementation changes, leading to a more robust design.

**Q8: "Favor composition over inheritance." Why is this a widely-accepted design principle?**

**A:**
1.  **Flexibility**: Composition is more flexible. You can change the composed object (the "part") at runtime, which you cannot do with a parent class in an inheritance hierarchy.
2.  **Loose Coupling**: Composition creates a looser coupling between classes than inheritance. A class that composes another is only dependent on its public API, not its implementation details.
3.  **Avoids Inheritance Issues**: It helps avoid the problems of deep, complex inheritance chains and the "fragile base class" problem.
4.  **Better Modeling**: Not all relationships are "is-a". Using composition for "has-a" relationships (a `Car` has an `Engine`) is a more accurate way to model the real world.
