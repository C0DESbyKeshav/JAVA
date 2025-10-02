public class Functions_and_Methods_09 {

    // Non-return type method without parameters
    static void voidMethodWithoutP() {
        System.out.println("This is a void method without parameters.");
    }
    
    // Non-return type method with parameters
    static void voidMethodWithP(String description) {
        System.out.println("This is a " + description + ".");
    }

    // Return type method without parameters
    static int returnMethodWithoutP() {
        return 42; // returning an integer value
    }

    // Return type method with parameters
    static int returnMethodWithP(int a, int b) {
        return a + b; // returning the sum of two integers
    }

    public static void main(String[] args) {
        // Methods.voidMethodWithoutP(); // Calling the method from another class
        voidMethodWithoutP(); // Calling the method

        voidMethodWithP("void method with parameters"); // Calling the method with argument

        int returnValue1 = returnMethodWithoutP(); // Calling the method and storing the return value
        System.out.println("Return value from returnMethodWithoutP: " + returnValue1);

        int returnValue2 = returnMethodWithP(10, 20); // Calling the method with arguments and storing the return value
        System.out.println("Return value from returnMethodWithP: " + returnValue2);
        
    }
}

// Functions and Methods in Java
// 1. Function: A block of code that performs a specific task, defined with a name, can take parameters, and may return a value.
// 2. Method: A function that is associated with an object or class, defined within a class, and can operate on the object's data.

// Types of Methods:
// 1. Return type
// 2. Non-return type (void)
// 3. Return type with parameters
// 4. Non-return type with parameters