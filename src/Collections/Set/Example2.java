package Collections.Set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Example2 {

    public static void main(String[] args) {

        // Set<Integer> set1 = Set.of(1,2,3,4,4);
        // System.out.println(set1); // this will throw exception because Set can't contain duplicated value

        Set<Integer> set2 = new HashSet<>();

        System.out.println("Doesn't allow duplicate");

        set2.add(100);
        set2.add(10);
        set2.add(100);
        set2.add(400);
        set2.add(300);
        set2.add(700);

        System.out.println("not sorted and not ordered");
        System.out.println(set2);


        Set<Integer> set3 = new LinkedHashSet<>(set2);
        System.out.println("ordered");
        System.out.println(set3);

        Set<Integer> set4 = new TreeSet<>(set2);
        System.out.println("sorted");
        System.out.println(set4);

    }
}
