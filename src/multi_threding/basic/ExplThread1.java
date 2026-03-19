package multi_threding.basic;

public class ExplThread1 {

    public static class MyThread extends Thread {

        @Override
        public void run() {
            System.out.println("task1");
            System.out.println("task2");
        }
    }

    public static void main(String[] args) {
        MyThread myThread = new MyThread();
        myThread.start();

        MyThread myThread2 = new MyThread();
        myThread2.start();
    }
}
