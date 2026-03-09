class Student {
    String name;
    int age;

    // Parameterized constructor
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
public class Constructor2 {
    public static void main(String[] args) {
        Student s = new Student("Ravi", 21);
        System.out.println(s.name + " " + s.age);
}
}
