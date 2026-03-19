package multi_threding.java_memory;

public class Example2 {
    public static class MyRunnable implements Runnable {
        int count = 0;
        @Override
        public void run() {
            for (int i=0; i<1000000; i++) {
                //synchronized (this) {
                    count++;
                //}
            }
            System.out.println(count);
        }
    }

    public static void main(String[] args) {

        MyRunnable runnable = new MyRunnable();
        Thread thread = new Thread(runnable);
        Thread thread2 = new Thread(runnable);
        thread.start();
        thread2.start();

    }
}
