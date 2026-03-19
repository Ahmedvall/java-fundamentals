package inheritance.example2;

public class B extends A {

    int y;

    B() {
        System.out.println("B");
    }

    B(int x) {
        super(x);
    }

    B(int x, int y) {
        this(x);
        this.y = y;
    }

}
