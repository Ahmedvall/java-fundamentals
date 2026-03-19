package Comparator_Comparable.comparator;

import java.util.Comparator;
import java.util.TreeSet;

public class Example {

    public static void main(String[] args) {

        Comparator<Dog> c1 = (o1, o2) -> o1.getAge() - o2.getAge();
        Comparator<Dog> c2 = (o1, o2) -> o1.getName().compareTo(o2.getName());

        var set = new TreeSet<Dog>(c2);

        set.add(new Dog(1, "D"));
        set.add(new Dog(13, "B"));
        set.add(new Dog(8, "F"));
        set.add(new Dog(10, "A"));

        set.forEach(System.out::println);
    }
}
