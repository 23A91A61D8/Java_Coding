// Grandparent Class
class Grandfather {

    void grandfatherProperty() {
        System.out.println("Grandfather owns land");
    }
}

// Parent Class
class Father extends Grandfather {

    void fatherProperty() {
        System.out.println("Father owns a house");
    }
}

// Child Class
class Son extends Father {

    void sonProperty() {
        System.out.println("Son owns a bike");
    }
}

// Main Class
public class MultilevelInheritance {

    public static void main(String[] args) {

        // Creating Son class object
        Son s = new Son();

        // Calling Grandfather class method
        s.grandfatherProperty();

        // Calling Father class method
        s.fatherProperty();

        // Calling Son class method
        s.sonProperty();
    }
}


//Output
// Grandfather owns land
//Father owns a house
//Son owns a bike
