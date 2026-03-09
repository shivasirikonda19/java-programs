class Student{
    String name;
    int age;

    Student(String name,int age)
    {
        this.name=name;
        this.age=age;
    }

}
public class Constructor3
{
    public static void main(String[] args) {
        Student s=new Student("shiva", 23);
        System.out.println(s.name + " " + s.age);
    }
}
