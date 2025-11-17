package com.learn.day04;

import java.util.ArrayList;
import java.util.List;

/**
 * Day 4: SOLID & Clean Code Demonstrations
 * 
 * Compile from src:
 *   javac com/learn/day04/Main.java
 * Run:
 *   java com.learn.day04.Main
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Day 4: SOLID & Clean Code Demos ---");

        demonstrateSRP();
        demonstrateOCP();
        demonstrateISP();
        demonstrateDIP();
        demonstrateComposition();
        demonstrateLSP();

        System.out.println("\n--- Demos Complete ---");
    }

    // 1) Single Responsibility Principle (SRP)
    private static void demonstrateSRP() {
        System.out.println("\n1) SRP Demo:");
        UserService userService = new UserService();
        EmailService emailService = new EmailService();
        ReportService reportService = new ReportService();

        AppSRP app = new AppSRP(userService, emailService, reportService);
        User user = new User("alice@example.com", "Alice");
        app.registerUser(user);
        app.sendWelcomeEmail(user);
        app.exportUserReport(user);
    }

    // 2) Open/Closed Principle (OCP)
    private static void demonstrateOCP() {
        System.out.println("\n2) OCP Demo:");
        PaymentData data = new PaymentData(499.99, "USD");

        PaymentProcessor processor = new PaymentProcessor();
        processor.process(new CreditCardPayment(), data);
        processor.process(new PaypalPayment(), data);

        // Add new payment method without modifying PaymentProcessor
        processor.process(new UpiPayment(), new PaymentData(199.00, "INR"));
    }

    // 3) Interface Segregation Principle (ISP)
    private static void demonstrateISP() {
        System.out.println("\n3) ISP Demo:");
        List<Workable> workers = new ArrayList<>();
        workers.add(new HumanWorker());
        workers.add(new RobotWorker());

        for (Workable worker : workers) {
            worker.work();
        }

        Feedable human = new HumanWorker();
        human.eat();
        // Robot doesn't implement Feedable: avoids unused method obligation
    }

    // 4) Dependency Inversion Principle (DIP) + DI
    private static void demonstrateDIP() {
        System.out.println("\n4) DIP & DI Demo:");
        ReportGenerator rgMySql = new ReportGenerator(new MySqlDatabase());
        rgMySql.generate("USER-123");

        ReportGenerator rgPostgres = new ReportGenerator(new PostgresDatabase());
        rgPostgres.generate("USER-456");
    }

    // 5) Composition over Inheritance
    private static void demonstrateComposition() {
        System.out.println("\n5) Composition over Inheritance Demo:");
        Car car = new Car(new GasolineEngine());
        car.start();
        System.out.println("Swapping engine at runtime...");
        car.swapEngine(new ElectricEngine());
        car.start();
    }

    // 6) Liskov Substitution Principle
    private static void demonstrateLSP() {
        System.out.println("\n6) LSP Demo (Rectangle vs Square):");

        Rectangle rect = new Rectangle();
        rect.setWidth(10);
        rect.setHeight(5);
        System.out.println("Rectangle area (10x5): " + rect.getArea());

        Rectangle squareAsRect = new Square();
        squareAsRect.setWidth(10);   // Square overrides to keep width=height=10
        squareAsRect.setHeight(5);   // Now sets both to 5 -> unexpected vs Rectangle expectation
        System.out.println("Square-as-Rectangle area (after 10 then 5): " + squareAsRect.getArea());
        System.out.println("Note: Setting width & height independently on Square breaks Rectangle expectations (LSP violation).");
    }
}

/* ============================
   SRP (Single Responsibility)
   ============================ */
class User {
    private final String email;
    private final String name;

    public User(String email, String name) {
        this.email = email;
        this.name = name;
    }
    public String getEmail() { return email; }
    public String getName() { return name; }
}

class UserService {
    public void register(User u) {
        System.out.println("Registering user: " + u.getEmail());
        // validate & persist...
    }
}

class EmailService {
    public void sendWelcome(User u) {
        System.out.println("Sending welcome email to: " + u.getEmail());
    }
}

class ReportService {
    public void exportUserReport(User u) {
        System.out.println("Exporting PDF report for user: " + u.getName());
    }
}

// Orchestration-only (no business logic here)
class AppSRP {
    private final UserService userService;
    private final EmailService emailService;
    private final ReportService reportService;

    public AppSRP(UserService userService, EmailService emailService, ReportService reportService) {
        this.userService = userService;
        this.emailService = emailService;
        this.reportService = reportService;
    }

    public void registerUser(User u) {
        userService.register(u);
    }

    public void sendWelcomeEmail(User u) {
        emailService.sendWelcome(u);
    }

    public void exportUserReport(User u) {
        reportService.exportUserReport(u);
    }
}

/* ============================
   OCP (Open/Closed Principle)
   ============================ */
class PaymentData {
    private final double amount;
    private final String currency;
    public PaymentData(double amount, String currency) {
        this.amount = amount;
        this.currency = currency;
    }
    public double getAmount() { return amount; }
    public String getCurrency() { return currency; }
}

interface PaymentMethod {
    void pay(PaymentData data);
}

class CreditCardPayment implements PaymentMethod {
    @Override
    public void pay(PaymentData data) {
        System.out.println("Paid by Credit Card: " + data.getAmount() + " " + data.getCurrency());
    }
}

class PaypalPayment implements PaymentMethod {
    @Override
    public void pay(PaymentData data) {
        System.out.println("Paid by PayPal: " + data.getAmount() + " " + data.getCurrency());
    }
}

class UpiPayment implements PaymentMethod {
    @Override
    public void pay(PaymentData data) {
        System.out.println("Paid by UPI: " + data.getAmount() + " " + data.getCurrency());
    }
}

class PaymentProcessor {
    public void process(PaymentMethod method, PaymentData data) {
        method.pay(data);
    }
}

/* ===================================
   ISP (Interface Segregation Principle)
   =================================== */
interface Workable {
    void work();
}
interface Feedable {
    void eat();
}
interface Maintainable {
    void maintain();
}

class HumanWorker implements Workable, Feedable, Maintainable {
    @Override
    public void work() { System.out.println("Human working..."); }
    @Override
    public void eat() { System.out.println("Human eating..."); }
    @Override
    public void maintain() { System.out.println("Human self-maintenance..."); }
}

class RobotWorker implements Workable, Maintainable {
    @Override
    public void work() { System.out.println("Robot working..."); }
    @Override
    public void maintain() { System.out.println("Robot maintenance scheduled..."); }
}

/* ===========================================
   DIP (Dependency Inversion) + Dependency Injection
   =========================================== */
interface Database {
    void save(Object o);
    Object findById(String id);
}

class MySqlDatabase implements Database {
    @Override
    public void save(Object o) { System.out.println("[MySQL] Saved: " + o); }
    @Override
    public Object findById(String id) {
        System.out.println("[MySQL] Fetching by id: " + id);
        return "Entity(" + id + ")";
    }
}

class PostgresDatabase implements Database {
    @Override
    public void save(Object o) { System.out.println("[Postgres] Saved: " + o); }
    @Override
    public Object findById(String id) {
        System.out.println("[Postgres] Fetching by id: " + id);
        return "Entity(" + id + ")";
    }
}

class ReportGenerator {
    private final Database db;
    public ReportGenerator(Database db) { this.db = db; }
    public void generate(String id) {
        Object entity = db.findById(id);
        System.out.println("Generating report for: " + entity);
    }
}

/* ===============================
   Composition over Inheritance
   =============================== */
interface Engine {
    void start();
}
class GasolineEngine implements Engine {
    @Override
    public void start() { System.out.println("Gasoline engine starting..."); }
}
class ElectricEngine implements Engine {
    @Override
    public void start() { System.out.println("Electric engine starting silently..."); }
}
class Car {
    private Engine engine;
    public Car(Engine engine) { this.engine = engine; }
    public void start() { engine.start(); }
    public void swapEngine(Engine e) { this.engine = e; }
}

/* ====================================
   LSP (Liskov Substitution Principle)
   ==================================== */
class Rectangle {
    protected int width;
    protected int height;
    public void setWidth(int w) { this.width = w; }
    public void setHeight(int h) { this.height = h; }
    public int getArea() { return width * height; }
}
class Square extends Rectangle {
    @Override
    public void setWidth(int w) {
        this.width = w;
        this.height = w; // keep square invariant: causes LSP violation vs Rectangle expectation
    }
    @Override
    public void setHeight(int h) {
        this.height = h;
        this.width = h;  // keep square invariant: causes LSP violation vs Rectangle expectation
    }
    // Alternative design would avoid inheriting mutable setters, or make Rectangle immutable.
}
