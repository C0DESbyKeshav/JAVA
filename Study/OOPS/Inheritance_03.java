package OOPS;

// *Multilevel Inheritance
// Grandparent -> Parent -> Child

// Grandparent class
class Grandparent {
    void showG() {
        System.out.println("Grandparent class method");
    }
}

// Parent class inheriting Grandparent class
class Parent extends Grandparent {
    void showP() {
        System.out.println("Parent class method");
    }
}

// Child class inheriting Parent class
class Child extends Parent {
    void showC() {
        System.out.println("Child class method");
    }
}

// *Multiple Inheritance (using interfaces)

interface Dad {
    void looks();
}

interface Mom {
    void behavior();
}

class Son implements Dad, Mom {
    public void looks() {
        System.out.println("Son looks like Dad");
    }

    public void behavior() {
        System.out.println("Son behaves like Mom");
    }
}

public class Inheritance_03 {
    public static void main(String[] args) {

        Child c = new Child();
        c.showG(); // calling method of Grandparent class
        c.showP(); // calling method of Parent class
        c.showC(); // calling method of Child class
    }
}

// Inheritance - acquiring properties (methods and fields) of another class
// 1. Single Inheritance - one class inherits another class
// 2. Multilevel Inheritance - a class inherits another class which is already inherited from
// another class
// 3. Hierarchical Inheritance - multiple classes inherit from a single class
// 4. Multiple Inheritance (using interfaces) - a class inherits from multiple classes (not
// possible with classes, only with interfaces)
// 5. Hybrid Inheritance (using interfaces) - a combination of two or more types of inheritance
// Note: Java does not support multiple inheritance with classes to avoid complexity and
// ambiguity. However, it can be achieved using interfaces.