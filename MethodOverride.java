class Parent{
    void show()
    {
        System.out.println("parent class");
    }
}
class Child extends Parent
{
    @Override
    void show()
    {
        System.out.println("child class");
    }
}

public class MethodOverride {
    public static void main(String[] args) {
    Parent p=new Child();
    p.show();

    }
}
