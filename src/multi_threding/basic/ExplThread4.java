package multi_threding.basic;

public class ExplThread4 {

    public static void main(String[] args) {
        Runnable runnable = () -> {
            String name = Thread.currentThread().getName();
            System.out.println("task 1 from Thread: "+ name);
            System.out.println("task 2 from Thread: "+ name);
        };

        Thread thread = new Thread(runnable, "The Thread TH#@$$4545");
        thread.start();
        Thread thread2 = new Thread(runnable);
        thread2.start();
    }
}
