package com.company.library;

public class Widget {
    public void a() {
        System.out.println("Called public method a()");
    }

    protected void b() {
        System.out.println("Called protected method b()");
    }

    void c() {
        System.out.println("Called default method c()");
    }

    private void d() {
        System.out.println("Called private method d()");
    }

    public void testPrivate() {
        System.out.println("Trying to call private method from within the class:");
        d(); // This is allowed
    }
