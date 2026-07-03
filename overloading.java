class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println(c.add(10, 20));
        System.out.println(c.add(10, 20, 30));
    }
}

class Demo {

    void show(int x) {
        System.out.println("Integer");
    }

    void show(String x) {
        System.out.println("String");
    }

    public static void main(String[] args) {

        Demo d = new Demo();

        d.show(10);
        d.show("Sanket");
    }
}