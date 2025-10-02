package OOPS;

class Animal {
    int legs;

    void eat() {
        System.out.println("eating...");
    }
}

// Encapsulation - binding data (attributes) and code (methods) together
class Employee {
    private int empId;
    // using access modifiers to restrict access to the data members
    // data hiding - making data members private and providing public getter and setter methods to access and update the value of private data members
    
    // Getter method for empId
    // getter - to get the value of private data member
    int getId() {
        return empId;
    }
    
    // Setter method for empId
    // setter - to set the value of private data member
    void setId(int id) {
        this.empId = id;
    }
}

public class Encapsulation_01 {
    public static void main(String[] args) {
        Animal dog = new Animal(); // creating an object of Animal class
        dog.legs = 4; // setting the legs property
        System.out.println("Dog has " + dog.legs + " legs.");
        dog.eat(); // calling the eat method
    }
}

// Six Pillars of OOPS
// 1. Class - a category or blueprint for creating objects, it is the logical
// entity
// 2. Objects - an instance of a class, it is the physical entity
// 3. Encapsulation
// 4. Abstraction
// 5. Inheritance
// 6. Polymorphism
