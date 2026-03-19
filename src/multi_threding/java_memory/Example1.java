package multi_threding.java_memory;

public class Example1 {

    public static class MyRunnable implements Runnable {
        int count = 0;
        Object object = new Object();

        MyRunnable() {}

        MyRunnable(Object object) {
            this.object = object;
        }

        @Override
        public void run() {
            for (int i=0; i<10; i++) {
                count++;
            }
            System.out.println(object);
            System.out.println(count);
        }
    }

    public static void main(String[] args) {

        Object o = new Object();

        MyRunnable runnable1 = new MyRunnable(o);
        MyRunnable runnable2 = new MyRunnable(o);
        Thread thread = new Thread(runnable1);
        thread.start();
        Thread thread2 = new Thread(runnable2);
        thread2.start();
    }
}
