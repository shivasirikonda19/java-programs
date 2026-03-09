abstract class Vehicle{
abstract void start();
}
class Bike extends Vehicle
{
    void start()
    {
        System.out.println("Bike is moving");
    }
}

public class Abstraction3
{
    public static void main(String args[])
    {
        Vehicle v= new Bike();
        v.start();
    }
}
