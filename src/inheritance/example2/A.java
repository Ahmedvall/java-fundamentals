package inheritance.example2;

public class A {

    private int x;

    public A() {
        System.out.println("A");
    }

    public A(int x) {
        this.x = x;
        System.out.println("A [ x = " + x + " ]");
    }
}
