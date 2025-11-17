# Day 4: SOLID & Clean Code - Quiz

Test your understanding of SOLID principles and clean code practices. Choose the best answer for each question.

---

**1. A class should have only one reason to change. This defines:**
a) Open/Closed Principle  
b) Single Responsibility Principle  
c) Liskov Substitution Principle  
d) Dependency Inversion Principle

**2. “Open for extension, closed for modification” is best achieved by:**
a) Inheritance without interfaces  
b) Using large switch/if-else in a single class  
c) Programming to interfaces and using polymorphism  
d) Copy-pasting methods to new classes

**3. Which violates the Liskov Substitution Principle?**
a) A subclass throws fewer checked exceptions than its parent  
b) A subclass strengthens postconditions of a method  
c) A `Square` subclass of `Rectangle` that breaks `setWidth`/`setHeight` expectations  
d) A subclass that overrides a method without changing semantics

**4. Interface Segregation Principle suggests:**
a) One big interface with all methods to avoid class proliferation  
b) Many small, focused interfaces clients can selectively implement  
c) Private methods in interfaces to hide complexity from clients  
d) Only abstract classes for shared behavior

**5. Dependency Inversion Principle states that:**
a) High-level modules should depend on low-level details  
b) Details should depend on abstractions, not the other way around  
c) Abstractions should depend on details for flexibility  
d) Concrete classes should be injected into interfaces

**6. Composition over inheritance is preferred because:**
a) Inheritance always causes runtime errors  
b) Composition enables runtime swapping of behavior and reduces coupling  
c) Inheritance prevents polymorphism  
d) Composition eliminates the need for interfaces

**7. Which is a symptom of a “God class”?**
a) Implements a single interface and one method  
b) Has too many responsibilities (manages DB, business logic, UI)  
c) Contains only data-transfer fields (POJO)  
d) Uses composition for one helper

**8. A clean way to add a new payment type to a `PaymentProcessor` respecting OCP:**
a) Add a new `if (type == NEW)` branch to `PaymentProcessor`  
b) Modify existing methods in `PaymentProcessor` to handle the new type  
c) Create a new class implementing `PaymentMethod` and register it with `PaymentProcessor`  
d) Duplicate `PaymentProcessor` for the new type

**9. Which statement about `final` methods and SOLID is most accurate?**
a) Marking all methods `final` always improves OCP  
b) `final` can help maintain invariants and prevent unsafe overrides, but overuse reduces extensibility  
c) `final` methods guarantee better performance and should be used everywhere  
d) `final` methods prevent dependency inversion

**10. Law of Demeter (principle of least knowledge) encourages:**
a) Deep method call chains: `a.getB().getC().doSomething()`  
b) Talking only to your immediate friends (your own fields, parameters, created objects)  
c) Using global singletons everywhere  
d) Exposing all internals via getters

**11. An example of ISP in a worker system is:**
a) One `Worker` interface with `work()`, `eat()`, `sleep()`, `maintain()`  
b) Splitting into `Workable`, `Feedable`, `Maintainable` so classes implement only what they need  
c) Using a single abstract worker base class  
d) Making all methods optional via default impls

**12. Clean code practice for exception handling:**
a) Swallow exceptions and continue silently  
b) Log-and-throw or map to meaningful domain exceptions at boundaries  
c) Throw `Exception` everywhere to avoid signatures  
d) Use `finalize()` for cleanup

---

### Answers

1. **b) Single Responsibility Principle**  
2. **c) Programming to interfaces and using polymorphism**  
3. **c) A `Square` subclass of `Rectangle` that breaks `setWidth`/`setHeight` expectations**  
4. **b) Many small, focused interfaces clients can selectively implement**  
5. **b) Details should depend on abstractions, not the other way around**  
6. **b) Composition enables runtime swapping of behavior and reduces coupling**  
7. **b) Has too many responsibilities (manages DB, business logic, UI)**  
8. **c) Create a new class implementing `PaymentMethod` and register it with `PaymentProcessor`**  
9. **b) `final` can help maintain invariants and prevent unsafe overrides, but overuse reduces extensibility**  
10. **b) Talking only to your immediate friends (your own fields, parameters, created objects)**  
11. **b) Splitting into `Workable`, `Feedable`, `Maintainable` so classes implement only what they need**  
12. **b) Log-and-throw or map to meaningful domain exceptions at boundaries**
