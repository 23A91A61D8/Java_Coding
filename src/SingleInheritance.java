// Parent Class
class Animal {

    // Parent class variable
    String name = "Dog";

    // Parent class method
    void eat() {
        System.out.println("Animal is eating");
    }
}

// Child Class
class Dog extends Animal {

    // Child class method
    void bark() {
        System.out.println("Dog is barking");
    }
}

// Main Class
public class SingleInheritance
{
    public static void main(String[] args) {

        // Creating an object of Dog class
        Dog d = new Dog();

        // Accessing parent class variable
        System.out.println(d.name);

        // Accessing parent class method
        d.eat();

        // Accessing child class method
        d.bark();
    }
}
// output
// Dog
// Animal is eating
// Dog is barking