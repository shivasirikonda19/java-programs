 abstract class Bike{
    abstract void run();
}
class Honda extends Bike{
    void run()
    {
        System.out.println("Bike is running");
    }
}

public class Abstraction2 { 
    public static void main(String[] args) {
        Bike b=new Honda();
        b.run();
    }
}

