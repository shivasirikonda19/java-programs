class Demo {
    private int a = 10;      // only inside this class
    int b = 20;              // default (same package)
    protected int c = 30;    // same package + subclasses
    public int d = 40;       // everywhere

    void show() {
        System.out.println(a + b + c + d); // all accessible here
    }
}

