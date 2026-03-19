package multi_threding.daemon;
public class Example1 {

    public static void main(String[] args) {

        Runnable runnable = () -> {
            while (true) {
                sleep(1000);
                System.out.println("Runnable Running....");
            }
        };

        Thread thread = new Thread(runnable);
        thread.setDaemon(true);
        thread.start();
        sleep(3443);
        System.out.println("Main Thread Done!");


    }

    public static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
