package varargs;

import java.util.Arrays;

public class MainMethode {

    public static void main(String... args) {
        // we can send args using intellij or cmd line...

        Arrays.stream(args).forEach(System.out::println);
    }
}
