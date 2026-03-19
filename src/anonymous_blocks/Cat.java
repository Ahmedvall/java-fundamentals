package anonymous_blocks;

public class Cat {

    String id;
    final static String name;


    static {
        name = "aaaaaa";
        System.out.println("Static Block 1 | name = " + name);
    }

    static {
        System.out.println("Static Block 2");
    }

    {
        System.out.println("Before Init Block 1");
    }

    {
        System.out.println("Before Init Block 2");
    }

    // We notice that this is the last thing that executes: after all anonymous blocks
    // wherever we put it in the class it will execute in the end.
    Cat(String id) {
        this.id = id;
        System.out.println("Init Cat ID = "+ id);
    }
}
