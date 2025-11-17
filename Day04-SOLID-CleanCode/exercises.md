# Day 4: SOLID & Clean Code – Exercises

Hands-on tasks to practice SOLID principles, composition over inheritance, and clean code patterns.

---

### Exercise 1: Single Responsibility Principle (SRP)

Refactor a “God class” into focused services.

1. Start with:
   ```java
   class UserService {
       void register(User u) { /* validate & save */ }
       void sendWelcomeEmail(User u) { /* SMTP code */ }
       void exportUserReport(User u) { /* PDF generation */ }
   }
   ```
2. Refactor into:
   - `UserService` (registration, validation)
   - `EmailService` (sending emails)
   - `ReportService` (PDF generation)
3. Show the new orchestration in an `App` class (no business logic inside `App`, only coordination).

Goal: A change in email/report doesn’t force changes in user registration code.

---

### Exercise 2: Open/Closed Principle (OCP)

Replace conditional logic with polymorphism.

1. Start with:
   ```java
   class PaymentProcessor {
       void process(String type, PaymentData data) {
           if ("CREDIT".equals(type)) { /* credit card logic */ }
           else if ("PAYPAL".equals(type)) { /* paypal logic */ }
           // ... grows over time
       }
   }
   ```
2. Refactor:
   - `interface PaymentMethod { void pay(PaymentData data); }`
   - Implement `CreditCardPayment`, `PaypalPayment`
   - `PaymentProcessor` depends on `PaymentMethod` (passed/injected), no if-else.
3. Add a new payment type `UPIPayment` without modifying `PaymentProcessor`.

Goal: New behavior via extension, not modification.

---

### Exercise 3: Liskov Substitution Principle (LSP)

Reason through Rectangle/Square design and fix violation.

1. Create `Rectangle` with `setWidth`, `setHeight`, `getArea`.
2. Create `Square extends Rectangle`; demonstrate how independent width/height setters violate expectations.
3. Fix design:
   - Option A: Make `Rectangle` immutable with constructor-only dimensions; provide `resize` returning a new instance with invariant checks.
   - Option B: Remove inheritance; have separate `Square` that does not inherit mutable setters, or common `Shape` interface.

Goal: Subtypes must not break base type expectations/contract.

---

### Exercise 4: Interface Segregation Principle (ISP)

Split a fat interface into role-specific ones.

1. Start with:
   ```java
   interface Worker {
       void work();
       void eat();
       void maintain();
   }
   ```
2. Refactor:
   - `interface Workable { void work(); }`
   - `interface Feedable { void eat(); }`
   - `interface Maintainable { void maintain(); }`
3. Implement:
   - `HumanWorker` implements `Workable, Feedable, Maintainable`
   - `RobotWorker` implements `Workable, Maintainable`
4. Demonstrate usage without forced methods.

Goal: Clients implement only what they need.

---

### Exercise 5: Dependency Inversion Principle (DIP) + Dependency Injection

Decouple high-level policy from low-level details.

1. Define:
   ```java
   interface Database {
       void save(Object o);
       Object findById(String id);
   }
   ```
2. Implement `MySqlDatabase`, `PostgresDatabase`.
3. `ReportGenerator` depends on `Database` abstraction:
   ```java
   class ReportGenerator {
       private final Database db;
       ReportGenerator(Database db) { this.db = db; }
       void generate(String id) { var entity = db.findById(id); /* format & output */ }
   }
   ```
4. Show switching DB implementations without changing `ReportGenerator`.

Goal: Abstractions at the boundary; details wired externally.

---

### Exercise 6: Composition over Inheritance

Compose behaviors instead of extending.

1. Define `interface Engine { void start(); }` with `GasolineEngine` and `ElectricEngine`.
2. `Car` has-an `Engine`:
   ```java
   class Car {
       private Engine engine;
       Car(Engine engine) { this.engine = engine; }
       void start() { engine.start(); }
       void swapEngine(Engine e) { this.engine = e; }
   }
   ```
3. Demonstrate runtime swapping: gasoline → electric.

Goal: Flexible behavior without tight coupling to a base class.

---

### Exercise 7: Clean Exception Handling

Map and log exceptions at boundaries; avoid swallowing.

1. Create service methods that can throw domain-specific exceptions (`InvalidUserException`, `PaymentFailedException`).
2. Show boundary mapping (e.g., controller) that logs and returns meaningful error codes/messages.
3. Replace `try { ... } catch (Exception e) {}` with specific catches and logging.

Goal: Transparent, maintainable error handling.

---

### Exercise 8: Law of Demeter (Least Knowledge)

Avoid train wrecks.

1. Identify and refactor:
   ```java
   order.getCustomer().getAddress().getCity().toUpperCase();
   ```
2. Add methods closer to the data:
   - `Customer#getCity()`, `Order#getCustomerCity()`
3. Replace deep chains with direct collaborators.

Goal: Talk only to immediate friends (your fields, parameters, created objects).

---

### Exercise 9: Small Code Smells

Fix these:
- Long method → extract methods
- Long parameter list → use value object/builder
- Magic numbers → constants/enums
- Mutable shared state → immutability or confined mutability

---

### Optional: Unit Tests

Write JUnit tests for:
- OCP Payment: each `PaymentMethod` processes data correctly
- DIP: `ReportGenerator` behavior remains stable when swapping DB implementations
- Composition: `Car` correctly delegates to engine and handles swapping
