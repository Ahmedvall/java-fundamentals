package multi_threding.basic;

public class ExplThread2 {

    public static class MyThread implements Runnable {
        @Override
        public void run() {
            System.out.println("task1");
            System.out.println("task2");
        }
    }

    public static void main(String[] args) {
        MyThread myThread = new MyThread();
        Thread thread = new Thread(myThread);
        thread.start();
    }
}
