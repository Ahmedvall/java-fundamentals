package modifiers_examples;

public class Cat {

    final String name;

    Cat(final String name) {
        this.name = name;
    }


    public final String hello() {
        return "Hello";
    }
}
