// Multiple Inheritance
// It has more than one parent classes
// First Interface
interface Fathers {

    void showFather(); // this is abstract method -> it is only heading it does not have body
}
// Second Interface
interface Mothers {

    void showMother();
}
// Child Class implementing both interfaces
class Child implements Fathers, Mothers {

    // Implementing Father interface method
    public void showFather() {
        System.out.println("Father is hardworking"); // body
    }

    // Implementing Mother interface method
    public void showMother() {
        System.out.println("Mother is caring");
    }

    // Child's own method
    void showChild() {
        System.out.println("Child loves both parents");
    }
}

// Main Class
public class MultipleInheritance {

    public static void main(String[] args) {

        // Creating Child object
        Child c = new Child();

        // Calling Father method
        c.showFather();

        // Calling Mother method
        c.showMother();

        // Calling Child's own method
        c.showChild();
    }
}
// out put
// Father is hardworking
//Mother is caring
//Child loves both parents
