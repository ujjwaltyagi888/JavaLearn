package com.company.app;

import com.company.library.Widget;

// 4. Create a subclass in a different package
class SuperWidget extends Widget {
    public void testAccess() {
        System.out.println("\n--- Access from Subclass (SuperWidget) ---");
        
        // public is always accessible
        System.out.print("Calling a(): ");
        a();

        // protected is accessible via inheritance
        System.out.print("Calling b(): ");
        b();

        // default (package-private) is NOT accessible from a different package
        // c(); // This would cause a compilation error
        System.out.println("Calling c(): (Compilation Error) Not accessible.");

        // private is NOT accessible from a subclass
        // d(); // This would cause a compilation error
        System.out.println("Calling d(): (Compilation Error) Not accessible.");
    }
}

public class Exercise4_Solution {
    public static void main(String[] args) {
        System.out.println("--- Access from Another Class (Main) in a different package ---");
        Widget widget = new Widget();

        // public is always accessible
        System.out.print("Calling widget.a(): ");
        widget.a();

        // protected is NOT accessible from a non-subclass in a different package
        // widget.b(); // This would cause a compilation error
        System.out.println("Calling widget.b(): (Compilation Error) Not accessible.");

        // default is NOT accessible from a different package
        // widget.c(); // This would cause a compilation error
        System.out.println("Calling widget.c(): (Compilation Error) Not accessible.");

        // private is never accessible from outside the class
        // widget.d(); // This would cause a compilation error
        System.out.println("Calling widget.d(): (Compilation Error) Not accessible.");

        // Demonstrate subclass access
        SuperWidget superWidget = new SuperWidget();
        superWidget.testAccess();
    }
}
