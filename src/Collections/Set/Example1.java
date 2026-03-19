package Collections.Set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Example1 {

    public static void main(String[] args) {
        Set<Integer> set1 = Set.of(1,2,3,4);
        Set<Integer> set2 = new HashSet<>(); // not order and not sorted
        Set<Integer> set3 = new LinkedHashSet<>(); // ordered
        Set<Integer> set4 = new TreeSet<>(); // sorted



        // List                       vs              set (Set)  / SortedSet / NavigableSet
        // ordered                                    not (always) ordered
        // indexed                                    not indexed
        // do allow duplication                       doesn't allow duplication

    }
}
