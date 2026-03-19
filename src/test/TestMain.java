package test;

import java.util.Arrays;
import java.util.stream.Collectors;

public class TestMain {
    public static void main(String[] args) {
//        String input = "123 ab chrgt plplpl";
        String input = "123habcrgt plplpl";
        reshape(5, input);
    }

    private static void reshape(int i, String input) {
        String s = input.replaceAll(" ", "");
        System.out.println(s);
        for(int k = 0; k<s.length(); k = k + i) {
            int and = Math.min(k + i, s.length());
            System.out.println(s.substring(k, and));
        }

    }
}
