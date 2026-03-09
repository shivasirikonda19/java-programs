interface A 
{
    void methodA();
}
interface B extends A{
    void methodB();
}
class Demo implements B
{
    public void methodA()
    {
        System.out.println("method a");
    }
    public void methodB()
    {
        System.out.println("method b");
    }

}
public class HybridInheritance {
    public static void main(String[] args) {
        Demo d=new Demo();
        d.methodA();
        d.methodB();
    }
}
