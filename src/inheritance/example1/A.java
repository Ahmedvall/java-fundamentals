package inheritance.example1;

import java.io.IOException;

public class A {

    String id;

    public A(){
    }

    public A(String id){
        this.id = id;
    }

    void m() {
        System.out.println("A");
    }

    final void no() {

    }

    static void s() {

    }

    Number type() {
        return 10;
    }


    String e() throws IOException {
        return "Hello A";
    }
}
