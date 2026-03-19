package varargs;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

//        m1();
//        System.out.println();
//        m1(1,2,3,4);
//
//        m2("hihi");
//        m2("hihi", 122,3,4,5,6);

        m3();
        // m3({1,2,3}, {4,5,6}); doesn't work like this !!
        m3(new int[]{1,2,3}, new int[]{4,5,6});
        m3(new int[][]{{1},{2,3},{4,5,6}});
    }

    static void m1(int... x) {
        Arrays.stream(x).mapToObj(i -> String.valueOf(i + " "))
                .collect(Collectors.toList())
                .forEach(System.out::print);
        System.out.println();
    }


//    void m2(int... y, String x)  -> this will always lead to compilation error... our varargs should be always specified in the end
    static void m2(String x, int... y) {
        System.out.println(x);
        m1(y);
    }

    static void m3(int[]...x) {
        Arrays.stream(x).forEach(Main::m1);
    }
}
