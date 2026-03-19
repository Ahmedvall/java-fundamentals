package Collections.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Example1 {

    public static void main(String[] args) {
        List<Integer> list1 = List.of(1,2,3,4,5);   // ImmutableCollections
        List<Integer> list2 = Arrays.asList(1,2,3,4,5); // ImmutableCollections

        List<Integer> list3 = new ArrayList<>();

        list3.add(1);
        list3.add(2);
        list3.add(3);
        list3.add(4);

        System.out.println(list3); // [1,2,3,4]

        list3.remove(1); // this will remove second int --> 2
        list3.remove((Integer) 1); // this will remove first occurrence of 1 --> at index 0

        System.out.println(list3); // [3,4]

    }
}
