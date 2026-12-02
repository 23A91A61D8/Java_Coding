// Encapsulation
class Student {

    // Step 1: Private variables
    private String name;  // variables use Private
    private int age;

    // Step 2: Getter methods
    public String getName() { // getter method which is public

        return name;
    }

    public int getAge() {

        return age;
    }

    // Step 3: Setter methods
    public void setName(String name) {

        this.name = name;
    }

    public void setAge(int age) {  // setter

        if (age > 0) {
            this.age = age;
        }
        else {
            System.out.println("Invalid Age");
        }
    }
}

public class Encapsulation {

    public static void main(String[] args) {

        // Creating object
        Student obj = new Student();

        // Setting values using setters
        obj.setName("Lakshmi");
        obj.setAge(21);

        // Getting values using getters
        System.out.println(obj.getName());
        System.out.println(obj.getAge());
    }
}
//output
//Lakshmi
//21