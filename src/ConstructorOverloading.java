class person
{
    String name;
    int age;
    //Constructor 1 : no argument
    person()
    {
        name = "Guest";
        age = 0;
    }
    //Constructor 2 : only name
    person(String n)
    {
        name = n;
        age = 18;
    }
    //Constructor 3 : only age
    person(int a)
    {
        name = "Guest";
        age = a;
    }
    //Constructor 4 : Both name and age
    person(String n, int a)
    {
        name = n;
        age = a;
    }
    void show()
    {
        System.out.println(name + " is " + age + " years old. ");
    }
}
public class ConstructorOverloading {
    public static void main(String[] args)
    {
        //Creating objects using Different Constructors
        person p1 = new person();
        person p2 = new person("Sowjanya");
        person p3 = new person(21);
        person p4 = new person("Venky", 22);
        //Displaying Details
        p1.show();
        p2.show();
        p3.show();
        p4.show();
    }
}
// output as :
// Guest is 0 years old.
// Sowjanya is 18 years old.
// Guest is 21 years old.
// Venky is 22 years old.
