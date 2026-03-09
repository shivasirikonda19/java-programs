class Student {
    String name;
    int age;

    // Parameterized constructor
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // main method (entry point)
    public class Constructor1
    {}
    public static void main(String[] args) {
        Student s = new Student("Ravi", 21);
        System.out.println(s.name + " " + s.age);
    }
}