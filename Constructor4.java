class Student{
    String name;
    int age;

    Student(String name,int age)
    {
        this.name=name;
        this.age=age;
    }

}
public class Constructor4
{
    public static void main(String[] args) {
        Student s=new Student( "shiva",19);
        System.out.println(s.name);
        System.out.println(s.age);
    }
}
