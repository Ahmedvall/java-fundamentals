package inheritance.example1;

import java.io.FileNotFoundException;

public class B extends A {

    Integer id; // we did hide or override the main type of this field from the parent Class

    public B() {
    }

    @Override
        // @Override annotation is optional
        // It helps us to be sure that we can't change the main method by having compiler error...
    void m() {
        System.out.println("B");
    }

//    we can't override this methode because it is final
//    void no() {
//
//    }

//   we can redefine or overload a static methode from the parent Class, but we can't override it....
//   because the static methode belong to the Class not to the Object
    static void s() {

    }

    static void s(int x) {

    }

    // this example show us that we can have a return type that extends from methode main return type which is in main Class
    // example here: Integer extends Number
    @Override
    Integer type() {
        return 5;
    }

    // same example applies to exceptions..
    // FileNotFoundException extends IOException
    @Override
    String e() throws FileNotFoundException {
        return "Hello B";
    }

}
