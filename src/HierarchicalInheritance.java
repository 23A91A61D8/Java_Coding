
// Parent Class
class LivingBeing {

    // Common method for all animals
    void eat() {
        System.out.println("Animals eat food");
    }
}

// First Child Class
class PetDog extends LivingBeing {

    void bark() {
        System.out.println("Dog barks");
    }
}

// Second Child Class
class PetCat extends LivingBeing {

    void meow() {
        System.out.println("Cat meows");
    }
}

// Third Child Class
class DomesticCow extends LivingBeing {

    void moo() {
        System.out.println("Cow moos");
    }
}

// Main Class
public class HierarchicalInheritance {

    public static void main(String[] args) {

        // Creating Dog object
        PetDog d = new PetDog();

        d.eat();
        d.bark();

        // Creating Cat object
        PetCat c = new PetCat();

        c.eat();
        c.meow();

        // Creating Cow object
        DomesticCow cw = new DomesticCow();

        cw.eat();
        cw.moo();
    }
}
// output
// Animals eat food
//Dog barks
//Animals eat food
//Cat meows
//Animals eat food
//Cow moos