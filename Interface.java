interface Vehicle
{
    void start();
}
class Car implements Vehicle
{
  public  void start()
    {
        System.out.println("car started");
    }
}

public class Interface {
    public static void main(String[] args) {
        Vehicle v= new Car();
        v.start();
    }
}
