package multi_threding.basic;

public class ExplThread3 {

    public static void main(String[] args) {

        // use Runnable as anonymous class:

        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("task 1");
                System.out.println("task 2");
            }
        };

        Thread thread = new Thread(runnable);
        thread.start();

    }
}
