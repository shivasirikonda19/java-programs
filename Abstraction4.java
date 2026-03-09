abstract class Vehicle
{
    abstract void start();
}
class Bike extends Vehicle{
    @Override
    void start()
    {
        
        System.out.println("Bike starts");
    }
}
public class Abstraction4
{
    public static void main(String[] args) {
        Vehicle v=new Bike();
        v.start();
    }
}
