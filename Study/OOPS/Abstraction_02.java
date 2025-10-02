package OOPS;

// Abstraction - hiding the implementation details and showing only the functionality to the user
abstract class AbstClass {
    public abstract void sound(); // abstract method (no body)
    // abstract method is not implemented in abstract class, it will be implemented
    // in another class, this is the hiding part

    // abstract class can have abstract methods and non-abstract methods
    public void greet() { // non-abstract method
        System.out.println("Konnichiwa!");
    }
}

// Abstract Classes are not 100% abstraction so we use Interface for 100% abstraction
interface AbstInterface {
    void eat(); // abstract method (no body)
    // all methods in interface are abstract by default, no need to use abstract keyword
    // interface is 100% abstraction
    // interface can have only abstract methods (until Java 7)
    // from Java 8, interface can have default and static methods with body
}

public class Abstraction_02 {

}
