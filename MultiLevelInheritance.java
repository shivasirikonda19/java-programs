class Animal{
    void sound()
    {
        System.out.println("animal barks ");
    }
}
class Dog extends Animal{
    void eat()
    {
        System.out.println("dog eats");
    }
}
class Cat extends Dog{
    void cry()
    {
        System.out.println("cat cries");
    }
}

public class MultiLevelInheritance {
    public static void main(String[] args) {
        Cat c=new Cat();
        c.sound();
        c.eat();
        c.cry();
    }
}
