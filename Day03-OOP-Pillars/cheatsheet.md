# Day 3: OOP Pillars - Cheatsheet

A one-page summary of the core OOP concepts for Day 3.

---

### The Four Pillars

| Pillar         | Core Idea                                      | How in Java                                          |
| :------------- | :--------------------------------------------- | :--------------------------------------------------- |
| **Encapsulation**| Bundle data + methods; hide data (`private`).  | `private` fields with `public` getters/setters.      |
| **Abstraction**  | Hide complexity; show only essentials.         | `abstract class` and `interface`.                    |
| **Inheritance**  | Inherit properties/behaviors ("is-a").         | `extends` keyword.                                   |
| **Polymorphism** | One thing, many forms (e.g., parent ref holds child obj). | Method overriding (runtime) & overloading (compile-time). |

---

### Overloading vs. Overriding

| Aspect         | Overloading (Compile-time)     | Overriding (Runtime)                  |
| :------------- | :----------------------------- | :------------------------------------ |
| **Location**   | Same class                     | Superclass vs. Subclass               |
| **Parameters** | **Must be different**          | **Must be the same**                  |
| **`private`?** | Yes, can overload private methods. | No, cannot override private methods. |
| **`static`?**  | Yes, can overload static methods. | No, can only hide, not override.      |

---

### Abstract Class vs. Interface

| Feature               | Abstract Class                               | Interface                                    |
| :-------------------- | :------------------------------------------- | :------------------------------------------- |
| **Relationship**      | "is-a" (e.g., `Car` is a `Vehicle`)          | "can-do" (e.g., `Car` can `BeDriven`)        |
| **Multiple Inheritance**| No (`extends` one class)                   | Yes (`implements` many interfaces)           |
| **Fields**            | Any type                                     | `public static final` only                   |
| **Constructors**      | Yes                                          | No                                           |
| **Shared Code**       | Can provide method implementations.          | Can provide `default` method implementations. |
| **When to Use**       | For a base with common state/functionality. | To define a contract for unrelated classes.  |

**Java 8+ Interface Features**:
*   **`default` methods**: Add new methods to interfaces with an implementation, ensuring backward compatibility.
*   **`static` methods**: Utility methods that belong to the interface itself.
*   **`private` methods** (Java 9+): Helper methods for `default` and `static` methods within the interface.

---

### Important Keywords

*   **`this`**: Refers to the **current object instance**.
    *   `this.field` to disambiguate from local variables.
    *   `this()` to call another constructor in the same class.

*   **`super`**: Refers to the **immediate parent class**.
    *   `super.method()` to call the parent's version of an overridden method.
    *   `super()` to call the parent's constructor (must be the first line in a subclass constructor).

*   **`abstract`**:
    *   On a class: The class cannot be instantiated.
    *   On a method: The method has no body and must be implemented by a concrete subclass.

*   **`final`**:
    *   On a class: The class cannot be extended.
    *   On a method: The method cannot be overridden.
