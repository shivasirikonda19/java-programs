 class Student {
   String name;
   int age;
    void display()
    {
        System.out.println(name + " " + age);
    }
    public static void main(String[] args) {
        Student s1= new Student();
        s1.name="shiva";
        s1.age=23;
        s1.display();
    }
}