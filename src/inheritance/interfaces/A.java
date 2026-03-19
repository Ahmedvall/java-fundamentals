package inheritance.interfaces;

public interface A { // by default: abstract

    int x = 10; // by default: public static final

    void demo(); // by default public abstract

    default void d() {
        System.out.println("Default");
    }

    static void s() { // you can use the private access mode only in static methods you want
        System.out.println("Static");
    }

    private static void s2() {
        System.out.println("Static");
    }
}
