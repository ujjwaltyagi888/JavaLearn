# Day 4: SOLID & Clean Code – Cheatsheet

Fast reference for SOLID principles, composition, and key clean code practices.

---

### SOLID Principles

S – Single Responsibility Principle (SRP)
- One class = one responsibility; one reason to change.
- Symptom of violation: “God class” doing DB, business logic, emails, reporting.

O – Open/Closed Principle (OCP)
- Open for extension, closed for modification.
- Achieve via interfaces + polymorphism; avoid growing if-else/switch.
- Pattern: Strategy
  ```java
  interface PaymentMethod { void pay(PaymentData d); }
  class CreditCardPayment implements PaymentMethod { public void pay(PaymentData d){ /*...*/ } }
  class Processor { private final PaymentMethod method; Processor(PaymentMethod m){ this.method = m; } }
  ```

L – Liskov Substitution Principle (LSP)
- Subtypes must be usable anywhere base type is expected, without breaking behavior.
- Classic pitfall: `Square extends Rectangle` with mutable setters.
- Fix by immutability or separate types implementing a common `Shape`.

I – Interface Segregation Principle (ISP)
- Prefer several small, role-specific interfaces over one “fat” interface.
- Example:
  ```java
  interface Workable { void work(); }
  interface Feedable { void eat(); }
  class Robot implements Workable { public void work(){ /*...*/ } }
  ```

D – Dependency Inversion Principle (DIP)
- High-level policies depend on abstractions, not on concrete details.
- Pattern: Dependency Injection (ctor/setter/DI framework)
  ```java
  interface Database { void save(Object o); }
  class ReportGenerator { private final Database db; ReportGenerator(Database db){ this.db = db; } }
  ```

---

### Composition over Inheritance

- Inheritance: tight coupling (“is-a”); only one parent; fragile base class risk.
- Composition: loose coupling (“has-a”); delegate behavior; can swap at runtime.
  ```java
  interface Engine { void start(); }
  class Car { private Engine engine; Car(Engine e){ this.engine = e; } void start(){ engine.start(); } }
  ```

Use inheritance when:
- Stable, true “is-a” hierarchy, leveraging polymorphism.
Prefer composition when:
- Behavior varies or should be swappable; avoid deep hierarchies.

---

### Clean Code Practices

Exceptions
- Don’t swallow; log-and-throw or map to domain exceptions at boundaries.
- Use specific exceptions; avoid generic `catch (Exception)`.

Law of Demeter (Least Knowledge)
- Avoid train wrecks: `a.getB().getC().doSomething()`
- Provide direct methods: `order.getCustomerCity()`.

APIs & Cohesion
- Narrow interfaces; consistent naming; avoid long parameter lists (use value objects/builders).

Immutability
- Prefer immutable value types for safety; reduces bugs and improves hash-based collections behavior.

Final Methods (use judiciously)
- Use `final` to protect invariants or critical security checks.
- Overuse reduces extensibility (affects OCP); balance based on API needs.

Smells & Remedies
- Long method → extract methods
- Magic numbers → constants/enums
- Mutable shared state → confine or make immutable
- Duplication → DRY with shared modules/utilities

---

### Quick Interview Soundbites

- SRP: “One class, one reason to change.”
- OCP: “Add via new classes implementing an interface; don’t edit existing code.”
- LSP: “Subtypes must honor base type contracts; square vs rectangle shows pitfalls.”
- ISP: “Clients should implement only what they use.”
- DIP: “High-level policies depend on abstractions; wire details externally.”
- Composition: “Swap behaviors at runtime; reduces coupling versus inheritance.”
