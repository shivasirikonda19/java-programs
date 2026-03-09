 abstract class Parent
{
    abstract void show();
} 
class Child extends Parent { 
    @Override
    void show()
    {
        System.out.println("child class");
    }
}
public class MethodOverriding
{
    public static void main(String[] args) {
       
        Child c=new Child();
        c.show();
        
    }
}