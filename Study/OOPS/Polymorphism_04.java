package OOPS;

public class Polymorphism_04 {
    // Compile-time polymorphism -> Method Overloading
    int add(int a, int b) {
        return a + b;
    }

    int add(float a, float b) {
        return (int) (a + b);
    }
    
    // Runtime polymorphism -> Method Overriding
    // function from which class to call is determined at runtime
    class A {
        void show() {
            System.out.println("Class A");
        }
    }

    class B extends A {
        @Override
        // @Override is an annotation that indicates that the method is being overridden
        void show() { // overriding the show method of class A
            System.out.println("Class B");
        }
    }
    
    public static void main(String[] args) {

    }
}

// Polymorphism - many forms
// 1. Compile-time polymorphism (Static binding) - method overloading, operator
// overloading
// 2. Runtime polymorphism (Dynamic binding) - method overriding
// *Note: Java does not support operator overloading except for the '+' operator
// which is used for both addition and string concatenation.