class Student{
    int add(int a,int b)
    {
        return a+b;
    }
    double add(double a,double b,double c){
        return a+b+c;
    }
}
public class MethodOverload
{
    public static void main(String[] args) {
        Student s=new Student();
        System.out.println(s.add(2, 3));
        System.out.println(s.add(2.5,3.5,4.5));
        
    }
}