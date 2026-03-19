package Collections.Deque;

import java.util.ArrayDeque;
import java.util.Deque;

public class Example {

    public static void main(String[] args) {
        // Deque -> stack -> LIFO
        // Deque -> queue -> FIFO


        Deque<Integer> a1 = new ArrayDeque<>();

        // --- expel1: using push and pop ---
        a1.push(1);
        a1.push(2);
        a1.push(3);
        a1.pop();



        // --- expel2: same as using addFirst and removeFirst ---
//        a1.addFirst(1);
//        a1.addFirst(2);
//        a1.addFirst(3);
//        a1.removeFirst();
         // output: [2,1]


        System.out.println(a1);

    }
}
