package Comparator_Comparable.comparable;

import java.util.TreeSet;

public class Example1 {

    public static void main(String[] args) {
        var set = new TreeSet<>();

        set.add(new Cat(10, "10"));
        set.add(new Cat(1, "1"));
        set.add(new Cat(2, "2"));
        set.add(new Cat(5, "5"));

        set.forEach(System.out::println);

    }
}
