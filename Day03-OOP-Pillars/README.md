# Day 3: OOP Pillars for Interviews

This section covers the four pillars of Object-Oriented Programming (OOP) and related concepts that are essential for any Java interview.

---

### 1. The Four Pillars of OOP

**a) Encapsulation**
*   **What it is**: The bundling of data (fields) and the methods that operate on that data into a single unit (a class). It also involves restricting direct access to an object's components, which is known as data hiding.
*   **How to achieve it**:
    1.  Declare the class fields as `private`.
    2.  Provide `public` "getter" and "setter" methods to access and modify the field values.
*   **Why it's important**: It protects the integrity of an object's data. By controlling access through methods, you can enforce validation rules and prevent the object from being put into an inconsistent state.

**b) Abstraction**
*   **What it is**: The concept of hiding complex implementation details and showing only the essential features of the object. It's about managing complexity.
*   **How to achieve it**:
    1.  **Abstract Classes**: A class that cannot be instantiated and may contain abstract methods (methods without a body).
    2.  **Interfaces**: A contract that defines a set of methods that a class must implement.
*   **"Real-world" example**: Think of a `PaymentService` interface. Your application code only needs to know about the `pay(amount)` method. The actual implementation could be `StripePaymentService` or `RazorpayPaymentService`, each with complex internal logic, but your code is abstracted away from those details.

**c) Inheritance**
*   **What it is**: A mechanism where a new class (subclass or child class) derives properties and behaviors (fields and methods) from an existing class (superclass or parent class).
*   **How to achieve it**: Using the `extends` keyword.
*   **Why it's important**: It promotes code reuse and establishes an "is-a" relationship (e.g., a `Car` is a `Vehicle`).

**d) Polymorphism**
*   **What it is**: The ability of an object to take on many forms. In Java, it means a parent class reference can be used to refer to a child class object.
*   **How to achieve it**:
    1.  **Method Overriding (Runtime Polymorphism)**: A subclass provides a specific implementation of a method that is already provided by its parent class.
    2.  **Method Overloading (Compile-time Polymorphism)**: A class has multiple methods with the same name but different parameters (different type, number, or order of parameters).
*   **Example**: `Vehicle myVehicle = new Car(); myVehicle.move();` Here, the `move()` method of the `Car` class is called at runtime, even though the reference type is `Vehicle`.

---

### 2. Method Overloading vs. Overriding

| Feature              | Method Overloading                  | Method Overriding                      |
| :------------------- | :---------------------------------- | :------------------------------------- |
| **Purpose**          | Increase readability of the program | Provide specific implementation in subclass |
| **Method Name**      | Must be the same                    | Must be the same                       |
| **Parameters**       | Must be different                   | Must be the same                       |
| **Return Type**      | Can be different                    | Must be the same or a covariant type   |
| **Relationship**     | Occurs within the same class        | Occurs between superclass and subclass |
| **Polymorphism Type**| Compile-time (static)               | Runtime (dynamic)                      |

---

### 3. `super` vs. `this`

*   **`this`**: A reference to the *current object*. It can be used to:
    *   Refer to the current class's instance variables.
    *   Invoke the current class's methods.
    *   Invoke an overloaded constructor of the current class (e.g., `this(arg1, arg2);`).

*   **`super`**: A reference to the *immediate parent class object*. It can be used to:
    *   Refer to the immediate parent's instance variables.
    *   Invoke the immediate parent's methods.
    *   Invoke the immediate parent's constructor (e.g., `super(arg1, arg2);`).

---

### 4. Abstract Classes vs. Interfaces

| Feature                       | Abstract Class                            | Interface                                     |
| :---------------------------- | :---------------------------------------- | :-------------------------------------------- |
| **Instantiation**             | Cannot be instantiated.                   | Cannot be instantiated.                       |
| **Methods**                   | Can have abstract and non-abstract methods. | All methods are implicitly `public` and `abstract` (before Java 8). |
| **Fields**                    | Can have any type of field (`final`, `static`, etc.). | Fields are implicitly `public`, `static`, and `final`. |
| **Constructors**              | Has constructors (called via `super()`).  | Does not have constructors.                   |
| **Inheritance**               | A class can extend only **one** abstract class. | A class can implement **multiple** interfaces. |
| **When to Use**               | When creating a base class with some common implementation and an "is-a" relationship. | When defining a contract or a capability that multiple, unrelated classes can share (a "can-do" relationship). |

**Java 8+ Interface Features**:
*   **`default` methods**: Provide a default implementation for a method. Classes that implement the interface can use this or override it. This allows adding new methods to interfaces without breaking existing implementations.
*   **`static` methods**: Methods that belong to the interface itself and can be called directly on the interface (e.g., `MyInterface.myStaticMethod()`).
*   **`private` methods** (Java 9+): Allow breaking down complex `default` or `static` methods into smaller, reusable private methods within the interface.
