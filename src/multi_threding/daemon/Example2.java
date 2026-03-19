package multi_threding.daemon;

public class Example2 {

    public static void main(String[] args) throws InterruptedException {
        Runnable runnable = () -> {
            for (int i=0; i<10; i++) {
                System.out.println("Runnable running....");
                sleep(1000);
            }
            System.out.println("Runnable Done!");
        };

        Thread thread = new Thread(runnable);
        thread.setDaemon(true);
        thread.start();

        sleep(3000);
        System.out.println("Main Thread Done");

        // to make the main thread wait for the sub-thread (thread)
        thread.join();
    }

    public static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
