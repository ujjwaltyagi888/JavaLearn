# Day 1: Java Basics - Exercises

These exercises are designed to be solved in a Java IDE. Create a new project and work through them to solidify your understanding. Solutions are provided in the `solutions` directory.

---

### Exercise 1: Implement `equals()` and `hashCode()`

**Task**: Create a `Book` class with two fields: `title` (String) and `author` (String).

1.  Create a constructor and getter methods for the fields.
2.  Override the `equals()` and `hashCode()` methods correctly.
3.  In a `main` method, create two `Book` instances with the same title and author.
4.  Create a `HashSet` and add one of the book instances to it.
5.  Use the `contains()` method to check if the set contains the *second* book instance. It should return `true`.

**Goal**: Understand the `equals` and `hashCode` contract and its importance for collections.

---

### Exercise 2: Create an Immutable Class

**Task**: Create an immutable `Credentials` class.

1.  The class should have two `private final` fields: `username` (String) and `password` (String).
2.  The class must be `final`.
3.  It should have a constructor to initialize the fields.
4.  Provide "getter" methods but **no** "setter" methods.
5.  In a `main` method, create an instance of `Credentials` and verify that you cannot change its state after creation.

**Goal**: Practice the rules for creating simple, immutable objects.

---

### Exercise 3: Defensive Copying

**Task**: Create an immutable `UserProfile` class that contains a mutable field.

1.  The class should have two fields: `name` (String) and `hobbies` (`List<String>`).
2.  Make the class `final` and its fields `private` and `final`.
3.  In the constructor, perform a **defensive copy** of the incoming `hobbies` list.
4.  In the `getHobbies()` getter method, return another **defensive copy** of the internal list.
5.  In a `main` method, create a `List` of hobbies, then create a `UserProfile` with it. After creation, add a new hobby to your original list. Verify that the `UserProfile` object's list of hobbies remains unchanged. Then, get the list from the `UserProfile` object and try to add a hobby to it. Verify again that the internal state of the `UserProfile` is not affected.

**Goal**: Understand how to maintain immutability when dealing with mutable component objects.

---

### Exercise 4: Access Modifiers

**Task**: Explore how access modifiers work across packages.

1.  Create two packages: `com.company.library` and `com.company.app`.
2.  In the `library` package, create a `public` class `Widget`.
    *   Give it four methods, one for each access modifier: `public void a()`, `protected void b()`, `void c()`, and `private void d()`. Each method should just print its name.
3.  In the `app` package, create a `Main` class.
    *   Try to call all four methods on a `Widget` instance. Which ones fail to compile?
4.  In the `app` package, create a `SuperWidget` class that `extends Widget`.
    *   Try to call the four methods from within the `SuperWidget` class. Which ones are accessible?

**Goal**: Practically demonstrate the visibility rules for `public`, `protected`, `default`, and `private`.

---

### Exercise 5: `try-finally` vs. `try-with-resources`

**Task**: Refactor a resource-handling method.

1.  Create a dummy `Resource` class that implements `AutoCloseable`. Its `close()` method should print "Resource closed."
    ```java
    class Resource implements AutoCloseable {
        public Resource() { System.out.println("Resource created."); }
        public void use() { System.out.println("Using resource."); }
        @Override
        public void close() { System.out.println("Resource closed."); }
    }
    ```
2.  Write a method that uses this `Resource` with a traditional `try-finally` block to ensure `close()` is called.
3.  Write a second method that does the same thing but uses a `try-with-resources` block.
4.  Discuss why the second approach is safer and more readable.

**Goal**: Appreciate the modern, safer way of handling resources in Java.
