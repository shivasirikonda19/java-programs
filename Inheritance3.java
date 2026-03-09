interface Animal
{
    void eat();
    
}
interface Dog {
    void bark();
   
}
class Cat implements Animal,Dog
{
    public void eat()
    {
        System.out.println("animal eats");
    }
    public void bark()
    {
        System.out.println("dog barks");
    }
}
public class Inheritance3
{
    public static void main(String[] args) {
        Cat c=new Cat();
        c.bark();
        c.eat();
    }
}