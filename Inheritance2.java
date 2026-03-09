class Animal
{
    void eat()
    {
        System.out.println("animal eats");
    }
}
class Dog extends Animal
{
    void bark()
    {
        System.out.println("Dog barks");
    }
}



public class Inheritance2 {
    public static void main(String[] args) {
        Dog d=new Dog();
        d.eat();
        d.bark();
    }
}
