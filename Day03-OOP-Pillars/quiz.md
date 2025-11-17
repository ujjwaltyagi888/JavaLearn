# Day 3: OOP Pillars - Quiz

Test your understanding of the Day 3 topics. Choose the best answer for each question.

---

**1. Hiding implementation details and showing only functionality is known as:**
a) Encapsulation
b) Abstraction
c) Inheritance
d) Polymorphism

**2. Which OOP concept is primarily achieved by making fields `private` and providing `public` getters/setters?**
a) Abstraction
b) Inheritance
c) Polymorphism
d) Encapsulation

**3. What is the relationship established by inheritance?**
a) "has-a"
b) "is-a"
c) "uses-a"
d) "can-do"

**4. A class having multiple methods with the same name but different parameters is an example of:**
a) Method overriding
b) Method hiding
c) Method overloading
d) Constructor chaining

**5. Which of the following is true about abstract classes?**
a) They can be instantiated.
b) A class can extend multiple abstract classes.
c) They can have both abstract and non-abstract methods.
d) They cannot have constructors.

**6. Which statement about interfaces is false?**
a) A class can implement multiple interfaces.
b) All fields in an interface are implicitly `public`, `static`, and `final`.
c) Interfaces can have constructors.
d) Since Java 8, interfaces can have `default` and `static` methods.

**7. A `Car` class extends `Vehicle`. Which of the following is a valid example of polymorphism?**
a) `Car myCar = new Car();`
b) `Vehicle myVehicle = new Vehicle();`
c) `Vehicle myVehicle = new Car();`
d) `Car myCar = new Vehicle();`

**8. What is the main purpose of the `super` keyword?**
a) To refer to the current object instance.
b) To call a method in the same class.
c) To access members of the parent class from a subclass.
d) To create a new instance of the parent class.

**9. Can you override a `final` method?**
a) Yes, but only in the immediate subclass.
b) Yes, if you also declare it as `final` in the subclass.
c) No, a `final` method cannot be overridden.
d) No, but you can hide it.

**10. What happens if a class implements two interfaces with a conflicting default method (same signature)?**
a) It randomly picks one of the default methods.
b) It results in a runtime exception.
c) It results in a compilation error, forcing the class to provide its own implementation.
d) The first interface listed in the `implements` clause wins.

---
### Answers

1.  **b) Abstraction**. Abstraction is about hiding the "how" and showing the "what".
2.  **d) Encapsulation**. This is the classic implementation of encapsulation and data hiding.
3.  **b) "is-a"**. A `Car` *is a* `Vehicle`.
4.  **c) Method overloading**. This is the definition of overloading.
5.  **c) They can have both abstract and non-abstract methods**. This allows them to provide some base functionality while leaving other parts to be defined by subclasses.
6.  **c) Interfaces can have constructors**. Interfaces cannot be instantiated, so they do not have constructors.
7.  **c) `Vehicle myVehicle = new Car();`**. A parent class reference holding a child class object is the classic example of polymorphism.
8.  **c) To access members of the parent class from a subclass**. This includes constructors, methods, and non-private fields.
9.  **c) No, a `final` method cannot be overridden**. This is the purpose of the `final` modifier on methods.
10. **c) It results in a compilation error, forcing the class to provide its own implementation**. The class must explicitly resolve the ambiguity.
