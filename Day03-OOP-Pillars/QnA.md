# Day 3: OOP Pillars - Q&A

This section contains common interview questions about Java's Object-Oriented Programming principles.

---

### Core Pillars

**Q1: Can you explain the four main principles of OOP?**

**A:**
1.  **Encapsulation**: Bundling data (fields) and methods that work on that data within a single unit, or class. It's implemented by making fields `private` and providing `public` getters and setters to control access and protect data integrity.
2.  **Abstraction**: Hiding complex implementation details and exposing only the necessary functionalities. This is achieved using `abstract classes` and `interfaces`. It helps manage complexity by providing a simplified view of an object.
3.  **Inheritance**: A mechanism where one class (subclass) acquires the properties and behaviors of another class (superclass). It promotes code reuse and creates an "is-a" relationship (e.g., a `Dog` is an `Animal`).
4.  **Polymorphism**: The ability of an object to take on many forms. In Java, this is primarily achieved through method overriding (runtime polymorphism), where a parent class reference can hold a child class object and invoke the child's methods.

**Q2: What's the difference between abstraction and encapsulation?**

**A:**
*   **Encapsulation** is about **data hiding** and bundling data with its related methods. It's a strategy to protect the internal state of an object.
*   **Abstraction** is about **hiding complexity** and showing only what is essential. It's a design-level concept that focuses on the "what" rather than the "how".
You can think of it this way: Abstraction is the design, and Encapsulation is the implementation.

---

### Overloading vs. Overriding

**Q3: What are the key differences between method overloading and method overriding?**

**A:**
*   **Overloading** happens in the **same class**, where multiple methods have the same name but different parameters. It's resolved at compile-time (static polymorphism).
*   **Overriding** happens between a **superclass and a subclass**, where the subclass provides a specific implementation for a method that's already defined in its parent. It's resolved at runtime (runtime polymorphism).

**Q4: Can you override a `private` or `static` method in Java?**

**A:**
*   You **cannot override a `private` method**. Private methods are not visible to subclasses, so the concept of overriding doesn't apply. If you define a method with the same signature in a subclass, it's a completely new method, not an override.
*   You **cannot override a `static` method**. Static methods belong to the class, not the object. You can "hide" a static method by defining another static method with the same signature in a subclass, but this is not polymorphism. The method called will depend on the reference type, not the object type.

---

### Abstract Classes and Interfaces

**Q5: When would you use an abstract class instead of an interface?**

**A:** Use an **abstract class** when:
*   You want to share code among several closely related classes (an "is-a" relationship).
*   You expect that classes that extend your abstract class have many common methods or fields.
*   You need to declare fields that are not `static` and `final`.

Use an **interface** when:
*   You expect that unrelated classes will implement your interface (e.g., `Comparable`, `Runnable`). It defines a "can-do" capability.
*   You want to specify the behavior of a particular data type, but you are not concerned about who implements its behavior.
*   You want to take advantage of multiple inheritance of type.

**Q6: What are `default` methods in an interface? Why were they added?**

**A:** A `default` method is a method in an interface that has an implementation. They were added in Java 8 to allow for **backward compatibility**. This feature enables adding new methods to existing interfaces without forcing all implementing classes to provide an implementation for the new method. For example, the `forEach` method was added to the `Iterable` interface without breaking all existing collections.

**Q7: Can a class implement two interfaces that have a default method with the same signature?**

**A:** Yes, but it leads to a problem known as the "diamond problem". If a class implements two interfaces that both have a `default` method with the exact same name and parameters, the compiler will force the implementing class to **override the method** and provide its own implementation to resolve the ambiguity.
