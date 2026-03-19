package a__data_types;

public class Example1 {

    /*
        primitives - numbers, characters, boolean (true or false)
        references - object
    */

    public static void main(String[] args) {

        byte b = 10; // 8-bit [-128, 127] : 256 values
        short s = 5; // 16-bit
        int i = 2000;
        long l1 = 99999999;
        long l2 = 99999999999L;


        int z = 045; // to use base-8
        System.out.println(z);

        z = 0xFF; // base-16  : [0, F]
        System.out.println(z);

        z = 0b0011;
        System.out.println(z);
    }

}
